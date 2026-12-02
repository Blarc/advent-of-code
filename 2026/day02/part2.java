public static String colors = "roygbv";
public static String waypoints = "roygbvroygbv";

public static int distance(char a, char b) {
    var first = waypoints.indexOf(a);
    var second = waypoints.indexOf(b, first + 1);
    return second - first;
}

public static char[] orderedByDistance(char c) {
    var ordered = new StringBuilder(waypoints.substring(colors.indexOf(c) + 1, colors.indexOf(c) + colors.length()));
    ordered.append(c);
    return ordered.reverse().toString().toCharArray();
}

void main(String[] args) throws IOException {
    try (var lines = Files.lines(Path.of(args[0]))) {
        var line = lines.findFirst().orElseThrow();
        System.out.println(line);

        var result = 0;
        var position = 'r';
        while (!line.isBlank()) {
            for (var next : orderedByDistance(position)) {
                if (line.contains(String.valueOf(next))) {
                    System.out.println(position + " -> " + next);
                    result += distance(position, next);
                    position = next;
                    line = line.replaceFirst(String.valueOf(next), "");
                    break;
                }
            }
        }

        System.out.println(result);
    }
}