public static int distance(char a, char b) {
    var waypoints = "roygbvroygbv";
    var first = waypoints.indexOf(a);
    var second = waypoints.indexOf(b, first + 1);
    return second - first;
}

void main(String[] args) throws IOException {
    try (var lines = Files.lines(Path.of(args[0]))) {
        var line = lines.findFirst().orElseThrow();
        var position = 'r';

        var result = 0;
        for (var c : line.toCharArray()) {
            result += distance(position, c);
            position = c;
        }

        System.out.println(result);
    }
}