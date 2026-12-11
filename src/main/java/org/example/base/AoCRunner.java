package org.example.base;

import org.example.aoc.aoc2015.AoC2015;
import org.example.aoc.aoc2016.AoC2016;
import org.example.aoc.aoc2017.AoC2017;
import org.example.aoc.aoc2019.AoC2019;
import org.example.aoc.aoc2020.AoC2020;
import org.example.aoc.aoc2021.AoC2021;
import org.example.aoc.aoc2022.AoC2022;
import org.example.aoc.aoc2023.AoC2023;
import org.example.aoc.aoc2024.AoC2024;
import org.example.aoc.aoc2025.AoC2025;
import org.example.aoc.aoc2026.AoC2026;
import org.example.base.result.ResultsPrinter;
import org.example.base.result.YearResult;
import org.example.cli.Cli;
import org.example.exceptions.YearNotFoundException;

import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class AoCRunner {

    private static final Map<String, Class<? extends AoCYear>> classes = Map.ofEntries(
            Map.entry("2015", AoC2015.class),
            Map.entry("2016", AoC2016.class),
            Map.entry("2017", AoC2017.class),
            Map.entry("2019", AoC2019.class),
            Map.entry("2020", AoC2020.class),
            Map.entry("2021", AoC2021.class),
            Map.entry("2022", AoC2022.class),
            Map.entry("2023", AoC2023.class),
            Map.entry("2024", AoC2024.class),
            Map.entry("2025", AoC2025.class),
            Map.entry("2026", AoC2026.class)
    );

    private AoCRunner() {

    }

    public static void start() {

        final List<YearResult> dayResults = Cli.getYear()
                .map(year -> List.of(runYear(year)))
                .orElseGet(AoCRunner::runAllYears);

        ResultsPrinter.log(dayResults);
    }

    private static List<YearResult> runAllYears() {

        return classes.values().stream().map(AoCRunner::runYear).toList();
    }

    private static YearResult runYear(String year) {

        return Optional.ofNullable(classes.get(year))
                .map(AoCRunner::runYear)
                .orElseThrow(YearNotFoundException::new);
    }

    private static YearResult runYear(Class<? extends AoCYear> c) {

        try {

            final AoCYear base = c.getDeclaredConstructor().newInstance();

            return base.run();
        } catch (InstantiationException |
                 IllegalAccessException |
                 InvocationTargetException |
                 NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }
}
