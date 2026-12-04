record Point(int x, int y) {
}

void main(String[] args) throws IOException {
    var map = new HashSet<Point>();
    try (var lines = Files.lines(Path.of(args[0]))) {
        var linesList = lines.toList();

        int height = linesList.size();
        int width = linesList.getFirst().length();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (linesList.get(y).charAt(x) == '#') {
                    map.add(new Point(x, y));
                }
            }
        }

        var result = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Point a = new Point(x, y);
                if (map.contains(a)) {
                    for (int x2 = x + 1; x2 < width; x2++) {
                        Point b = new Point(x2, y);
                        int dx = x2 - x;
                        if (map.contains(b)) {
                            Point c = new Point(x, y + dx);
                            Point d = new Point(x2, y + dx);
                            // System.out.println(a + " " + b + " " + c + " " + d);
                            if (map.contains(c) && map.contains(d)) {
                                // System.out.println("square exists");
                                result++;
                            }
                        }
                    }
                }
            }
        }

        System.out.println(result);
    }
}