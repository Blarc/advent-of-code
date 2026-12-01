void main(String[] args) throws IOException {
    try (var lines = Files.lines(Path.of(args[0]))) {
        var result = lines
                .map(Integer::parseInt)
                .collect(Collectors.groupingBy(i -> i, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed())
                .limit(3)
                .mapToInt(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);

        System.out.println(result);
    }
}