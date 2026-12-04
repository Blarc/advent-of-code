record Point(int x, int y) {
}

List<Point> otherTwo(Point a, Point c) {
    int dx = c.x - a.x;
    int dy = c.y - a.y;

    if (Math.abs(dx % 2) != Math.abs(dy % 2)) {
        return List.of();
    }

    var b = new Point((a.x + c.x - dy) / 2, (a.y + c.y + dx) / 2);
    var d = new Point((a.x + c.x + dy) / 2, (a.y + c.y - dx) / 2);

    return List.of(b, d);
}

void main(String[] args) throws IOException {
    List<Point> list = new ArrayList<>();
    try (var lines = Files.lines(Path.of(args[0]))) {
        var linesList = lines.toList();

        int height = linesList.size();
        int width = linesList.getFirst().length();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (linesList.get(y).charAt(x) == '#') {
                    list.add(new Point(x, y));
                }
            }
        }

        var result = 0;
        HashSet<Point> map = new HashSet<>(list);
        HashSet<String> visited = new HashSet<>();
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                var otherTwo = otherTwo(list.get(i), list.get(j));
                if (otherTwo.size() == 2 && map.containsAll(otherTwo) && !visited.contains(list.get(i) + "" + list.get(j))) {
                    // System.out.println(list.get(i) + " " + list.get(j) + " " + otherTwo);
                    result++;
                    visited.add(otherTwo.getLast() + "" + otherTwo.getFirst());
                    visited.add(otherTwo.getFirst() + "" + otherTwo.getLast());
                }
            }
        }

        System.out.println(result);


    }
}