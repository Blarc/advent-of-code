record Coordinate(int x, int y) {
}

record Node(int id, Coordinate coordinate, List<Integer> neighbours) {
    boolean isOpen() {
        return coordinate == null;
    }

    int openNeighbours(HashMap<Integer, Node> map) {
        return Math.toIntExact(
                neighbours.stream()
                        .map(map::get)
                        .filter(Node::isOpen)
                        .count()
        );
    }

    int hasNeighbour(Coordinate c, HashMap<Integer, Node> map) {
        return Math.toIntExact(neighbours.stream()
                .map(map::get)
                .filter(n -> n.coordinate != null)
                .filter(n -> n.coordinate.equals(c))
                .count());
    }
}

void main(String[] args) throws IOException {
    try (var lines = Files.lines(Path.of(args[0]))) {
        List<String> linesList = lines.toList();

        var map = new HashMap<Integer, Node>();
        for (var line : linesList) {
            var s = line.split("-");
            var id = Integer.parseInt(s[0]);
            s = s[1].split(",");

            if (!map.containsKey(id)) {
                map.put(id, new Node(id, null, new ArrayList<>()));
            }

            for (var c : s) {
                var cid = Integer.parseInt(c);
                if (!map.containsKey(cid)) {
                    map.put(cid, new Node(cid, null, new ArrayList<>()));
                }
                map.get(id).neighbours().add(cid);
                map.get(cid).neighbours().add(id);
            }
        }

        var knownPoints = new HashMap<Integer, Coordinate>();
        knownPoints.put(1, new Coordinate(47, 30));
        knownPoints.put(2, new Coordinate(29, 59));
        knownPoints.put(3, new Coordinate(56, 35));

        System.out.println("Number of vertices: " + map.size());
        int squareSize = (int) Math.sqrt(map.size());
        System.out.println("Square size: " + squareSize);

        var corners = map.values().stream()
                .filter(node -> node.neighbours().size() == 2)
                .toList();

        for (var corner : corners) {
            // Reset the map
            map.forEach((k, n) -> map.put(k, new Node(k, null, n.neighbours())));

            System.out.println("Corner: " + corner.id);
            corner = new Node(corner.id, new Coordinate(0, 0), corner.neighbours());
            map.put(corner.id, corner);

            var current = corner;
            for (int y = 0; y < squareSize; y++) {
                var firstInLine = new Node(current.id, new Coordinate(0, y), current.neighbours());
                for (int x = 0; x < squareSize; x++) {
                    var coordinate = new Coordinate(x, y);
                    var newNode = new Node(current.id, coordinate, current.neighbours());
                    map.put(newNode.id, newNode);
                    // System.out.printf("%5d ", newNode.id);

                    if (x == squareSize - 1) {
                        current = getNext(firstInLine, map);
                    } else {
                        current = getNext(newNode, map);
                    }
                }
                // System.out.println();
            }

            if (isCorrectOrientation(knownPoints, map)) {
                var dx = knownPoints.get(1).x - map.get(1).coordinate.x;
                var dy = knownPoints.get(1).y - map.get(1).coordinate.y;
                var c = map.get(2026).coordinate;
                System.out.printf("Result: %d,%d\n", c.x + dx, c.y + dy);
                break;
            } else {
                System.out.println("Incorrect orientation");
            }
        }
    }

}

private static boolean isCorrectOrientation(HashMap<Integer, Coordinate> knownPoints, HashMap<Integer, Node> map) {
    var dx = knownPoints.get(1).x - map.get(1).coordinate.x;
    var dy = knownPoints.get(1).y - map.get(1).coordinate.y;
    for (int i = 2; i < 4; i++) {
        var dxx = knownPoints.get(i).x - map.get(i).coordinate.x;
        var dyy = knownPoints.get(i).y - map.get(i).coordinate.y;

        if (dxx != dx || dyy != dy) {
            return false;
        }
    }
    return true;
}

private static Node getNext(Node current, HashMap<Integer, Node> map) {
    var above = new Coordinate(current.coordinate.x + 1, current.coordinate.y - 1);
    return current.neighbours().stream()
            .map(map::get)
            .filter(Node::isOpen)
            .sorted(Comparator.comparingInt(n -> n.openNeighbours(map)))
            .max(Comparator.comparingInt(n -> n.hasNeighbour(above, map)))
            .orElse(null);
}