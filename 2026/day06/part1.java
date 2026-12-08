record Node(int id, int distance) { }


void main(String[] args) throws IOException {
    try (var lines = Files.lines(Path.of(args[0]))) {
        List<String> linesList = lines.toList();

        var map = new HashMap<Integer, HashSet<Integer>>();
        for (var line : linesList) {
            var s = line.split("-");
            var id = Integer.parseInt(s[0]);
            s = s[1].split(",");

            if (!map.containsKey(id)) {
                map.put(id, new HashSet<>());
            }

            for (var c : s) {
                var cid = Integer.parseInt(c);
                if (!map.containsKey(cid)) {
                    map.put(cid, new HashSet<>());
                }
                map.get(id).add(cid);
                map.get(cid).add(id);
            }
        }

        var corners = map.entrySet().stream()
                .filter(e -> e.getValue().size() == 2)
                .map(Map.Entry::getKey)
                .toList();

        System.out.println("Corners: " + corners);

        System.out.println("Number of vertices: " + map.size());
        int squareSize = (int) Math.sqrt(map.size());
        System.out.println("Square size: " + squareSize);

        var endResult = new HashSet<Integer>();
        for (var cornerId : corners) {
            var result = new HashSet<Integer>();

            var queue = new LinkedList<Node>();
            queue.add(new Node(cornerId, 0));

            var visited = new HashSet<Integer>();
            visited.add(cornerId);

            while (!queue.isEmpty()) {
                var current = queue.removeFirst();

                if (current.distance == squareSize - 1 && map.get(current.id).size() == 4) {
                    // System.out.println("Result: " + current);
                    result.add(current.id);
                }

                if (current.distance == squareSize) {
                    continue;
                }

                for (var neighbor : map.get(current.id)) {
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        queue.add(new Node(neighbor, current.distance + 1));
                    }
                }
            }

            if (endResult.isEmpty()) {
                endResult.addAll(result);
            } else {
                endResult.retainAll(result);
            }
            System.out.println("Result: " + endResult);


        }

        System.out.println(endResult);
    }
}