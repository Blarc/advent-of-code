enum OperationType {
    APPEND, MULTIPLY, DIVIDE, REPLACE, TO_OCTAL, REMOVE_RIGHT;
}

record Operation(int a, int b, OperationType type) {
    int compute(int input) {
        return switch (this.type) {
            case APPEND -> input * 10 + this.a;
            case MULTIPLY -> input * this.a;
            case DIVIDE -> input / this.a;
            case REPLACE -> {
                var string_a = Integer.toString(input);
                var string_b = Integer.toString(this.a);
                var string_c = Integer.toString(this.b);
                string_a = string_a.replace(string_b, string_c);
                yield Integer.parseInt(string_a);
            }
            case TO_OCTAL -> {
                var octal = Integer.toOctalString(input);
                yield Integer.parseInt(octal);
            }
            case REMOVE_RIGHT -> input / 10;
        };
    }
}

void solve(int a, Set<Integer> visited, List<Operation> ops) {
    if (visited.contains(a)) {
        return;
    }

    if (a / 10000 >= 1) {
        return;
    }

    visited.add(a);
    for (var op : ops) {
        var x = op.compute(a);
        solve(x, visited, ops);
    }
}

void main(String[] args) throws IOException {
    try (var lines = Files.lines(Path.of(args[0]))) {

        var ops = Arrays.stream(lines.toList().getFirst().split(" ")).map(line -> line.replace("[", "")).map(line -> line.replace("]", "")).map(line -> {
            if (line.startsWith("*")) {
                var a = Integer.parseInt(line.substring(1));
                return new Operation(a, 0, OperationType.MULTIPLY);
            } else if (line.startsWith("/")) {
                var a = Integer.parseInt(line.substring(1));
                return new Operation(a, 0, OperationType.DIVIDE);
            } else if (line.contains("->")) {
                var a = Integer.parseInt(line.substring(0, line.indexOf("->")));
                var b = Integer.parseInt(line.substring(line.indexOf("->") + 2));
                return new Operation(a, b, OperationType.REPLACE);
            } else if (line.contains("oct")) {
                return new Operation(0, 0, OperationType.TO_OCTAL);
            } else if (line.contains("bksp")) {
                return new Operation(0, 0, OperationType.REMOVE_RIGHT);
            } else {
                var a = Integer.parseInt(line);
                return new Operation(a, 0, OperationType.APPEND);
            }
        }).toList();
        System.out.println(ops);

        Set<Integer> visited = new HashSet<>();
        solve(0, visited, ops);

        // System.out.println(visited);

        var result = visited.stream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(result);
    }
}