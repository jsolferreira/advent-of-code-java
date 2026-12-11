package org.example.aoc.aoc2026;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

class Day01 extends AoC2026Day<List<Integer>> {

    @Override
    protected List<Integer> parseInput(String strInput) {

        return strInput.lines()
                .map(Integer::parseInt)
                .toList();
    }

    @Override
    protected Integer partOne(List<Integer> input) {

        return input.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Comparator.comparingLong((Map.Entry<Integer, Long> x) -> x.getValue()).reversed())
                .limit(3)
                .reduce(1, (x, y) -> x * y.getKey(), Integer::compareTo);
    }

    @Override
    protected Integer partTwo(List<Integer> input) {

        return input.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Comparator.comparingLong(Map.Entry::getValue))
                .limit(3)
                .reduce(1, (x, y) -> x * y.getKey(), Integer::compareTo);
    }

    @Override
    protected String getDay() {

        return "day01";
    }
}
