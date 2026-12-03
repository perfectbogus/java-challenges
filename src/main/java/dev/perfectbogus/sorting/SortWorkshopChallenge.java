package dev.perfectbogus.sorting;

import java.util.*;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

record ShopItem(String name, String category, int priceCents, int stock) {}

enum WorkLevel { LOW, MEDIUM, HIGH }

enum WorkStatus { TODO, DOING, DONE }

record WorkTask(String name, WorkStatus status, WorkLevel level) {}

record LeagueTeam(String name, int points, int goalsFor, int goalsAgainst) {}

record GridPoint(int x, int y) {}

record LibraryBook(String title, String author, int year) {}

/**
 * 15 easy challenges about sorting with Comparators.
 *
 * General rules:
 *  - Never modify the list or array you receive; return a new one.
 *  - Sorting must be stable: items that compare equal keep their original order.
 *  - Lists can be big (up to 100,000 items), so use a real sort.
 *  - Do not use subtraction to compare numbers (it overflows); use Integer.compare / Long.compare.
 */
public class SortWorkshopChallenge {

    // ---------------------------------------------------------------
    // Challenge 1: sortByPriceThenName
    // Sort the items by priceCents ascending, then by name ascending
    // (normal text order). If both are equal, keep the original order.
    // Prices can be any int, including Integer.MIN_VALUE and Integer.MAX_VALUE.
    //
    // Example: pen 150, notebook 300, eraser 150, ruler 200
    //          -> eraser, pen, ruler, notebook
    // ---------------------------------------------------------------
    public static List<ShopItem> sortByPriceThenName(List<ShopItem> items) {
        return items.stream()
                .sorted(Comparator.comparing(ShopItem::priceCents).thenComparing(ShopItem::name))
                .toList();
    }

    // ---------------------------------------------------------------
    // Challenge 2: sortByLevelDescending
    // Sort the tasks by level: HIGH first, then MEDIUM, then LOW.
    // Tasks with the same level keep their original order.
    //
    // Example: a(LOW), b(HIGH), c(MEDIUM), d(HIGH) -> b, d, c, a
    // ---------------------------------------------------------------
    public static List<WorkTask> sortByLevelDescending(List<WorkTask> tasks) {
        return tasks.stream()
                .sorted(Comparator.comparing(WorkTask::level, Comparator.reverseOrder()))
                .toList();
    }

    // ---------------------------------------------------------------
    // Challenge 3: sortByStatusThenLevel
    // Sort the tasks by:
    //   1. status in this order: DOING, TODO, DONE (not the declaration order!)
    //   2. level from HIGH to LOW
    //   3. name ascending
    // Still equal: keep the original order.
    //
    // Example: a(TODO,LOW), b(DOING,MEDIUM), c(DONE,HIGH), d(TODO,HIGH),
    //          e(DOING,HIGH), f(TODO,HIGH)  -> e, b, d, f, a, c
    // ---------------------------------------------------------------
    public static List<WorkTask> sortByStatusThenLevel(List<WorkTask> tasks) {
        Map<WorkStatus, Integer> map = Map.of(WorkStatus.DOING, 0, WorkStatus.TODO, 1, WorkStatus.DONE, 2);
        Comparator<WorkTask> byStatus = Comparator.comparingInt(w -> map.get(w.status()));
        Comparator<WorkTask> byLevel = Comparator.comparing(WorkTask::level, Comparator.reverseOrder());
        Comparator<WorkTask> byName = Comparator.comparing(WorkTask::name);
         return tasks.stream()
                 .sorted(byStatus.thenComparing(byLevel).thenComparing(byName))
                 .toList();
    }

    // ---------------------------------------------------------------
    // Challenge 4: leagueTable
    // Order the teams like a football table:
    //   1. points, highest first
    //   2. goal difference (goalsFor - goalsAgainst), highest first
    //   3. goalsFor, highest first
    //   4. name ascending
    // Still equal: keep the original order.
    //
    // Example: A(10 pts, goals 5-3), B(10 pts, goals 4-1), C(12 pts, goals 1-9),
    //          D(10 pts, goals 9-7)
    //          C has the most points; B has difference +3; D and A both have +2,
    //          and D scored more goals  -> C, B, D, A
    // ---------------------------------------------------------------
    public static List<LeagueTeam> leagueTable(List<LeagueTeam> teams) {
        return teams.stream()
                .sorted(Comparator.comparing(LeagueTeam::points, Comparator.reverseOrder())
                        .thenComparing(l -> l.goalsFor() - l.goalsAgainst(), Comparator.reverseOrder())
                        .thenComparing(LeagueTeam::goalsFor, Comparator.reverseOrder())
                        .thenComparing(LeagueTeam::name))
                .toList();
    }

    // ---------------------------------------------------------------
    // Challenge 5: sortPointsByDistance
    // Sort the points by their squared distance from (0, 0), nearest first.
    // Squared distance = x*x + y*y. Coordinates can be up to +-1,000,000,000.
    // Ties: smaller x first, then smaller y first. Still equal: keep the order.
    //
    // Example: (3,4), (0,5), (1,1), (-3,-4)
    //          (3,4), (0,5) and (-3,-4) are all at 25, so x decides
    //          -> (1,1), (-3,-4), (0,5), (3,4)
    // ---------------------------------------------------------------
    public static List<GridPoint> sortPointsByDistance(List<GridPoint> points) {
        return points.stream()
                .sorted(Comparator.<GridPoint>comparingLong( point -> (long) point.x() * point.x() + (long) point.y() * point.y())
                        .thenComparingInt(GridPoint::x)
                        .thenComparingInt(GridPoint::y))
                .toList();
    }

    // ---------------------------------------------------------------
    // Challenge 6: sortIntervals
    // Each row is {start, end}. Sort the rows by start ascending, then by
    // end ascending. Return a NEW outer array that holds the same row
    // arrays. The input array must not be reordered. Stable.
    //
    // Example: {{5,6},{1,9},{1,3},{2,2}} -> {{1,3},{1,9},{2,2},{5,6}}
    // ---------------------------------------------------------------
    public static int[][] sortIntervals(int[][] intervals) {
        return Arrays.stream(intervals)
                .sorted(Comparator.comparingInt((int[] row) -> row[0])
                        .thenComparingInt(row -> row[1]))
                .toArray(int[][]::new);
    }

    // ---------------------------------------------------------------
    // Challenge 7: sortArrays
    // Sort a list of int arrays:
    //   1. shorter arrays first
    //   2. same length: compare element by element, the array with the
    //      smaller value at the first difference goes first
    // Equal arrays keep their original order. Values can be any int.
    //
    // Example: {5}, {1,2,3}, {1,2}, {1,1,9}, {0}  -> {0}, {5}, {1,2}, {1,1,9}, {1,2,3}
    // ---------------------------------------------------------------
    public static List<int[]> sortArrays(List<int[]> arrays) {
        return arrays.stream()
                .sorted(Comparator.comparingInt((int[] row) -> row.length)
                        .thenComparing(Arrays::compare))
                .toList();
    }

    // ---------------------------------------------------------------
    // Challenge 8: sortListsBySum
    // Sort the lists by the sum of their elements, smallest first.
    // The sum can exceed the int range, so compute it as a long.
    // An empty list has sum 0. Ties: the list with fewer elements first.
    // Still equal: keep the original order.
    //
    // Example: [3,4], [7], [1,1,1], [], [-2]  -> [-2], [], [1,1,1], [7], [3,4]
    // ---------------------------------------------------------------
    public static List<List<Integer>> sortListsBySum(List<List<Integer>> lists) {
        Map<List<Integer>, Long> map = lists.stream().collect(Collectors.toMap(
                Function.identity(),
                l -> l.stream().mapToLong(Integer::longValue).sum(),
                (existing, incoming) -> existing,
                IdentityHashMap::new
        ));

        return lists.stream()
                .sorted(Comparator.comparing((List<Integer> list) -> map.get(list)).thenComparing(List::size))
                .toList();
    }

    // ---------------------------------------------------------------
    // Challenge 9: sortByRemainder
    // Sort the numbers by their remainder when divided by k (k >= 1),
    // smallest remainder first. The remainder is the mathematical one,
    // always between 0 and k-1 (so -1 mod 3 is 2, not -1).
    // Ties: smaller number first. Still equal: keep the order.
    //
    // Example: [5,3,9,4,1], k=3      -> [3,9,1,4,5]
    //          [-1,-2,-3,1,2], k=3   -> [-3,-2,1,-1,2]
    // ---------------------------------------------------------------
    public static List<Integer> sortByRemainder(List<Integer> numbers, int k) {
        return numbers.stream()
                .sorted(Comparator.comparing((Integer i) -> Math.floorMod(i, k)).thenComparingInt(i -> i))
                .toList();
    }

    // ---------------------------------------------------------------
    // Challenge 10: naturalSort
    // Each name is lowercase letters followed by optional digits
    // (no leading zeros, at most 9 digits), like "item", "item7", "abc12".
    // Sort by the letters first (normal text order), then by the number
    // as a NUMBER. A name without digits goes before the names with digits.
    //
    // Example: item10, item2, item1, item, abc5 -> abc5, item, item1, item2, item10
    // ---------------------------------------------------------------
    public static List<String> naturalSort(List<String> names) {
        return names.stream()
                .sorted(Comparator.comparing((String s) -> letters(s))
                        .thenComparing(s -> number(s)))
                .toList();
    }

    private static String letters(String s) {
        int i = 0;
        while (i < s.length() && !Character.isDigit(s.charAt(i))) i++;
        return s.substring(0, i);
    }

    private static int number(String s) {
        int start = letters(s).length();
        return start == s.length() ? -1 : Integer.parseInt(s.substring(start));
    }

    // ---------------------------------------------------------------
    // Challenge 11: categoriesByTotalValue
    // The value of an item is priceCents * stock (use long, it can be big).
    // Return the distinct categories, sorted by the total value of all
    // their items, highest first. Ties: category name ascending.
    //
    // Example: pen(office,150,10), clip(office,100,5), desk(furniture,5000,2),
    //          lamp(furniture,2000,1), ball(toys,200,10)
    //          office = 2000, furniture = 12000, toys = 2000
    //          -> furniture, office, toys
    // ---------------------------------------------------------------
    public static List<String> categoriesByTotalValue(List<ShopItem> items) {
        Map<String, Long> map = items.stream().collect(Collectors.groupingBy(
                ShopItem::category,
                Collectors.summingLong(i -> (long) i.priceCents() * i.stock())
        ));
        Comparator<Map.Entry<String, Long>> byValueDesc = Map.Entry.<String, Long>comparingByValue().reversed();
        Comparator<Map.Entry<String, Long>> byKey = Map.Entry.comparingByKey();
        return map.entrySet().stream()
                .sorted(byValueDesc.thenComparing(byKey))
                .map(entry -> entry.getKey())
                .toList();
    }

    // ---------------------------------------------------------------
    // Challenge 12: byField
    // Return a Comparator for ShopItem. The field is "name" (text order),
    // "price" (priceCents) or "stock". When ascending is false the order
    // must be exactly the reverse. Items that are equal in that field
    // must compare as 0 (no hidden tie-breaker).
    //
    // Example: byField("price", false).compare(itemWithPrice10, itemWithPrice5) < 0
    // ---------------------------------------------------------------
    public static Comparator<ShopItem> byField(String field, boolean ascending) {
        Comparator<ShopItem> comparator = switch (field) {
            case "name" -> Comparator.comparing(ShopItem::name);
            case "price" -> Comparator.comparingInt(ShopItem::priceCents);
            case "stock" -> Comparator.comparingInt(ShopItem::stock);
            default -> throw new IllegalArgumentException("Unknown field: " + field);
        };
        return ascending ? comparator : comparator.reversed();
    }

    public static Comparator<ShopItem> byFieldExtended(String field, boolean ascending) {
        return switch(field) {
            case "name" -> ascending ? Comparator.comparing(ShopItem::name) : Comparator.comparing(ShopItem::name, Comparator.reverseOrder());
            case "price" -> ascending ? Comparator.comparing(ShopItem::priceCents) : Comparator.comparing(ShopItem::priceCents, Comparator.reverseOrder());
            case "stock" -> ascending ? Comparator.comparing(ShopItem::stock) : Comparator.comparing(ShopItem::stock, Comparator.reverseOrder());
            default -> throw new IllegalArgumentException("Unknown field: " + field);
        };
    }

    // ---------------------------------------------------------------
    // Challenge 13: mostStocked
    // Return the item with the highest stock. Ties: the lowest priceCents.
    // Still tied: the one that appears first in the list.
    // The list is never empty.
    //
    // Example: a(stock 5, price 9), b(stock 7, price 20), c(stock 7, price 10),
    //          d(stock 7, price 10) -> c
    // ---------------------------------------------------------------
    public static ShopItem mostStocked(List<ShopItem> items) {
        return items.stream()
                .max(Comparator.comparingInt(ShopItem::stock)
                        .thenComparing(Comparator.comparingInt(ShopItem::priceCents).reversed()))
                .get();
    }

    // ---------------------------------------------------------------
    // Challenge 14: sortBooks
    // Sort the books by:
    //   1. author in alphabetical order, ignoring upper/lower case
    //   2. same author (ignoring case): newest year first
    //   3. same year: title ascending (normal text order)
    // Still equal: keep the original order.
    //
    // Example: (b,tolkien,1954), (a,Tolkien,1937), (c,austen,1813), (d,TOLKIEN,1954)
    //          -> c, b, d, a
    // ---------------------------------------------------------------
    public static List<LibraryBook> sortBooks(List<LibraryBook> books) {
        return books.stream()
                .sorted(Comparator.comparing(LibraryBook::author, String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(LibraryBook::year, Comparator.reverseOrder())
                        .thenComparing(LibraryBook::title))
                .toList();
    }

    // ---------------------------------------------------------------
    // Challenge 15: sortByComparators
    // Sort the words with a list of comparators: use the first one, if it
    // says two words are equal use the second one, and so on.
    // If all of them say equal (or the list of comparators is empty),
    // keep the original order.
    //
    // Example: words [bb, a, cc, d], comparators [by length]
    //          -> [a, d, bb, cc]
    //          comparators [by length, reverse text order] -> [d, a, cc, bb]
    // ---------------------------------------------------------------
    public static List<String> sortByComparators(List<String> words, List<Comparator<String>> comparators) {
        if (comparators.isEmpty()) return new ArrayList<>(words);
        Comparator<String> all = (a, b) -> 0;
        for (Comparator<String> c : comparators) all = all.thenComparing(c);
        return words.stream().sorted(all).toList();
    }

    public static List<String> sortByComparatorsExtended(List<String> words, List<Comparator<String>> comparators) {
        if (comparators.isEmpty()) return new ArrayList<>(words);
        Comparator<String> all = comparators.get(0);
        for (int i = 1; i < comparators.size(); i++) {
            all = all.thenComparing(comparators.get(i));
        }
        return words.stream().sorted(all).toList();
    }
}
