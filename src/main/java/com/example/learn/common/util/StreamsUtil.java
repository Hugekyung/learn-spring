package com.example.learn.common.util;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class StreamsUtil {
    private StreamsUtil() {}

    /**
     * Example: counts by first letter (A-Z) ignoring blanks/nulls.
     */
    public static Map<Character, Long> countByInitial(List<String> names) {
        Objects.requireNonNull(names);
        return names.stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(s -> Character.toUpperCase(s.charAt(0)))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

    /**
     * Example: sum amounts by category using groupingBy + summing.
     */
    public static Map<String, Integer> sumByCategory(List<Item> items) {
        Objects.requireNonNull(items);
        return items.stream()
                .collect(Collectors.groupingBy(Item::category, Collectors.summingInt(Item::amount)));
    }

    /**
     * Example: top N categories by total amount.
     */
    public static List<Map.Entry<String, Integer>> topCategories(List<Item> items, int limit) {
        var sums = sumByCategory(items);
        return sums.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder()))
                .limit(Math.max(limit, 0))
                .toList();
    }

    /**
     * Sample immutable record used by stream utilities.
     */
    public record Item(String category, int amount) {}
}

