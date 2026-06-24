package org.example.aoc.aoc2015;

import org.example.aoc.utils.Pair;

import java.util.regex.Pattern;

class Day12 extends AoC2015Day<String> {

    @Override
    protected String parseInput(String strInput) {

        return strInput;
    }

    @Override
    protected Integer partOne(String input) {

        int total = 0;
        int n = 0;
        int number = 0;

        for (int i = input.length() - 1; i >= 0; i--) {

            char c = input.charAt(i);

            if (Character.isDigit(c)) {

                n += (int) (Character.getNumericValue(c) * Math.pow(10, number));
                number++;
            } else if (c == '-') {

                n = -n;
            } else {
                total += n;
                number = 0;
                n = 0;
            }
        }

        return total;
    }

    @Override
    protected Integer partTwo(String input) {

        final Pair<Integer, Integer> p = dive(input, input.length() - 1);

        return p.left();
    }

    private Pair<Integer, Integer> dive(String input, int pos) {
        int total = 0;
        int n = 0;
        int number = 0;

        String redWord = ":\"red\"";
        int wordPos = redWord.length() - 1;
        boolean redFound = false;

        for (int i = pos; i >= 0; i--) {

            char c = input.charAt(i);

            if (!redFound) {

                if (wordPos < 0) {
                    redFound = true;
                    continue;
                }

                if (c == redWord.charAt(wordPos)) {
                    wordPos--;
                    continue;
                }
            }

            wordPos = redWord.length() - 1;

            if (c == '}') {
                Pair<Integer, Integer> p = dive(input, i - 1);
                total += p.left();
                i =  p.right();
            } else if (c == '{') {

                return new Pair<>(redFound ? 0 : total, i);
            } else if (Character.isDigit(c)) {

                n += (int) (Character.getNumericValue(c) * Math.pow(10, number));
                number++;
            } else if (c == '-') {

                n = -n;
            } else {
                total += n;
                number = 0;
                n = 0;
            }
        }

        return new Pair<>(total, pos);
    }

    @Override
    protected String getDay() {

        return "day12";
    }
}
