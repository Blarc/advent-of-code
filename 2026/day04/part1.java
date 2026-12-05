boolean contains(String s, String sub) {
    for (int i = 0; i < sub.length(); i++) {
        if (s.charAt(i) != sub.charAt(i) && sub.charAt(i) != '?') {
            return false;
        }
    }
    return true;
}

int solve(String input, List<String> chars) {
    var candidateSubs = new LinkedList<String>();

    if (input.charAt(0) == '?') {
        for (var c : chars) {
            String sub = input.substring(0, 0) + c;
            candidateSubs.add(sub);
        }
    } else  {
        String sub = input.substring(0, 1);
        candidateSubs.add(sub);
    }

    while (!candidateSubs.isEmpty()) {
        var sub = candidateSubs.removeFirst();
        var factor = input.length() / sub.length() + 1;
        var solution = sub.repeat(factor);

        if (contains(solution, input)) {
            return sub.length();
        } else {
            var index = sub.length();
            if (input.charAt(index) == '?') {
                for (var c : chars) {
                    candidateSubs.add(sub + c);
                }
            } else {
                candidateSubs.add(sub + input.charAt(index));
            }
        }
    }

    return 0;
}

void main(String[] args) throws IOException {
    try (var lines = Files.lines(Path.of(args[0]))) {
        var result = 0;
        for (var line : lines.toList()) {
            System.out.println(line);
            var chars = new ArrayList<>(Arrays.stream(line.split("")).distinct().filter(c -> !c.equals("?")).toList());
            if (chars.isEmpty()) {
                chars.add("a");
            }
            System.out.println(chars);
            result += solve(line, chars);
        }
        // Too low: 5742
        System.out.println(result);
    }
}