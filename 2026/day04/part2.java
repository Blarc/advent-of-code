boolean equals(String a, String b) {
    for (int i = 0; i < a.length(); i++) {
        if (a.charAt(i) != b.charAt(i) && a.charAt(i) != '?' && b.charAt(i) != '?') {
            return false;
        }
    }
    return true;
}

int solve(String input) {
    for (int i = 1; i < input.length(); i++) {
        var substrings = new ArrayList<String>();
        for (int j = 0; j < input.length() - i; j += i) {
            substrings.add(input.substring(j, j + i));
        }

        var solved = true;
        for (int j = 0; j < substrings.size()-1; j++) {
            var a = substrings.get(j);
            var b = substrings.get(j + 1);
            if (!equals(a, b)) {
                solved = false;
                break;
            }
        }

        if (solved) {
            return i;
        }

    }
    return 0;
}

void main(String[] args) throws IOException {
    try (var lines = Files.lines(Path.of(args[0]))) {
        var result = 0;
        var bigLine = lines.collect(Collectors.joining());
        result = solve(bigLine);
        System.out.println(result);
    }
}