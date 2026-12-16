package dev.perfectbogus.comparators;

import java.sql.Array;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

record CpPerson(String name, int age, String city) {}

/**
 * 15 easy challenges about sorting with Comparators.
 *
 * General rules:
 *  - Never modify the arguments (lists, arrays, maps); return new ones.
 *  - Sorting must be stable: items that compare equal keep their original order.
 *  - Lists can be big (up to 100,000 items), so use a real sort.
 *  - Do not use subtraction to compare numbers (it overflows); use Integer.compare / Long.compare.
 */
public class ComparatorGymChallenge {

    // ---------------------------------------------------------------
    // Challenge 1: sortByLastLetter
    // Sort the words by their LAST character (normal character order),
    // smallest first. Words are never empty. Words with the same last
    // character keep their original order.
    //
    // Example: [bat, apple, cab, kite] -> [cab, apple, kite, bat]
    // ---------------------------------------------------------------
    public static List<String> sortByLastLetter(List<String> words) {
        return words.stream().sorted(Comparator.comparing(s -> s.charAt(s.length() - 1))).toList();
    }

    // ---------------------------------------------------------------
    // Challenge 2: sortByVowelCount
    // Sort the words by how many vowels they have (a, e, i, o, u, upper or
    // lower case), fewer vowels first. Ties: normal text order. Still equal
    // (the same word twice): keep the original order.
    //
    // Example: [sky, banana, tree, a, queue] -> [sky, a, tree, banana, queue]
    //          (0, 3, 2, 1 and 4 vowels)
    // ---------------------------------------------------------------
    public static List<String> sortByVowelCount(List<String> words) {
        return words.stream()
                .sorted(Comparator.comparingInt(ComparatorGymChallenge::countVowels)
                        .thenComparing(String::compareTo))
                .toList();
    }

    private static int countVowels(String word) {
        final String vowels = "aeiouAEIOU";
        int count = 0;
        for (char c : word.toCharArray()) {
            if (vowels.indexOf(c) != -1) count++;
        }
        return count;
    }

    // ---------------------------------------------------------------
    // Challenge 3: sortByDigitSum
    // Sort the numbers by the sum of their digits (ignore the minus sign),
    // smallest sum first. Ties: smaller number first. Any int is possible,
    // including Integer.MIN_VALUE (digit sum 47).
    //
    // Example: [19, 3, 12, 21, -3, 100] -> [100, -3, 3, 12, 21, 19]
    //          (sums 1, 3, 3, 3, 3, 10)
    // ---------------------------------------------------------------
    public static List<Integer> sortByDigitSum(List<Integer> numbers) {
        return numbers.stream()
                .sorted(Comparator.comparingInt(ComparatorGymChallenge::digitSum)
                        .thenComparingInt(n -> n))
                .toList();
    }

    private static int digitSum(int n) {
        long v = Math.abs((long) n);
        int sum = 0;
        while (v > 0) {
            sum += (int) (v % 10);
            v /= 10;
        }
        return sum;
    }

    public static List<Integer> sortByDigitSumExtended(List<Integer> numbers) {
        return numbers.stream()
                .sorted(Comparator.comparingLong(ComparatorGymChallenge::sumDigits)
                        .thenComparing(Integer::compareTo))
                .toList();
    }

    private static long sumDigits(int number) {
        final String n = String.valueOf(Math.abs((long)number));
        long sum = 0;
        for (char c : n.toCharArray()) {
            sum += c - '0';
        }
        return sum;
    }
    // ---------------------------------------------------------------
    // Challenge 4: sortPeople
    // Sort the people by:
    //   1. city in alphabetical order, ignoring upper/lower case
    //   2. same city (ignoring case): older people first
    //   3. same age: name ascending (normal text order)
    // Still equal: keep the original order.
    //
    // Example: (ana,30,Paris), (bob,25,paris), (cy,30,Berlin), (dan,30,PARIS)
    //          -> cy, ana, dan, bob
    // ---------------------------------------------------------------
    public static List<CpPerson> sortPeople(List<CpPerson> people) {
        return people.stream()
                .sorted(Comparator.comparing(CpPerson::city, String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(CpPerson::age, Comparator.reverseOrder())
                        .thenComparing(CpPerson::name))
                .toList();
    }

    // ---------------------------------------------------------------
    // Challenge 5: sortNullsLast
    // The list can contain nulls. Sort the non-null words by length (shortest
    // first), then in normal text order. All the nulls go at the END.
    //
    // Example: [bb, null, a, Ab, null, c] -> [a, c, Ab, bb, null, null]
    // ---------------------------------------------------------------
    public static List<String> sortNullsLast(List<String> words) {
        return words.stream()
                .sorted(Comparator.nullsLast(Comparator.comparingInt(String::length)
                        .thenComparing(w -> w)))
                .toList();
    }

    // ---------------------------------------------------------------
    // Challenge 6: sortKeysByValue
    // Return the keys of the map sorted by their value, biggest value first.
    // Ties: key ascending (normal text order).
    //
    // Example: {a=2, b=5, c=2, d=9} -> [d, b, a, c]
    // ---------------------------------------------------------------
    public static List<String> sortKeysByValue(Map<String, Integer> map) {
        Comparator<Map.Entry<String, Integer>> byValueDesc = Map.Entry.<String, Integer>comparingByValue().reversed();
        return map.entrySet().stream()
                .sorted(byValueDesc.thenComparing(Map.Entry.comparingByKey()))
                .map(Map.Entry::getKey)
                .toList();
    }

    // ---------------------------------------------------------------
    // Challenge 7: argsort
    // Return the INDEXES that would put the values in ascending order
    // (do not change the values array). Equal values: the smaller index first.
    // Values can be any int.
    //
    // Example: [30, 10, 20, 10] -> [1, 3, 2, 0]
    //          (values at those indexes: 10, 10, 20, 30)
    // ---------------------------------------------------------------
    public static int[] argsort(int[] values) {
        Integer[] idx = new Integer[values.length];
        for (int i = 0; i < idx.length; i++) {
            idx[i] = i;
        }
        Arrays.sort(idx, Comparator.comparingInt(x -> values[x]));
        int[] result = new int[idx.length];
        for (int i = 0; i < result.length; i++) {
            result[i] = idx[i];
        }
        return result;
    }

    // ---------------------------------------------------------------
    // Challenge 8: topK
    // Return the k biggest numbers, biggest first. Duplicates count
    // separately. 0 <= k <= numbers.size(). The list can have 100,000 items.
    //
    // Example: ([5, 1, 9, 3, 9, 7], 3) -> [9, 9, 7]
    //          ([5, 1], 0)             -> []
    // ---------------------------------------------------------------
    public static List<Integer> topK(List<Integer> numbers, int k) {
        PriorityQueue<Integer> q = new PriorityQueue<>();
        for (int x : numbers) {
            q.add(x);
            if (q.size() > k) {
                q.poll();
            }
        }
        List<Integer> res = new ArrayList<>(q);
        res.sort(Comparator.reverseOrder());
        return res;
    }

    public static List<Integer> topKMaxHeap(List<Integer> numbers, int k) {
        PriorityQueue<Integer> q = new PriorityQueue<>(Comparator.reverseOrder());
        q.addAll(numbers);
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            res.add(q.poll());
        }
        return res;
    }

    // ---------------------------------------------------------------
    // Challenge 9: mergeSorted
    // Both lists are already sorted according to `order`. Return one list with
    // all the items, sorted according to `order` too. When two items are equal
    // for `order`, the one from list `a` goes first.
    //
    // Example: a=[1,4,9], b=[2,4,10], natural order -> [1,2,4,4,9,10]
    //          order by absolute value, a=[1,-4,9], b=[4,-9]
    //          -> [1,-4,4,9,-9]
    // ---------------------------------------------------------------
    public static List<Integer> mergeSorted(List<Integer> a, List<Integer> b, Comparator<Integer> order) {
        List<Integer> result = new ArrayList<>(a.size() + b.size());
        int i = 0;
        int j = 0;
        while (i < a.size() && j < b.size()) {
            if (order.compare(b.get(j), a.get(i)) < 0) {
                result.add(b.get(j++));
            } else {
                result.add(a.get(i++));
            }
        }
        while (i < a.size()) result.add(a.get(i++));
        while (j < b.size()) result.add(b.get(j++));
        return result;
    }

    // ---------------------------------------------------------------
    // Challenge 10: insertSorted
    // `sorted` is already sorted according to `order`. Return a NEW list with
    // `value` inserted in the right place. If some items are equal to `value`
    // for `order`, put the new one AFTER all of them. The original list stays
    // as it was.
    //
    // Example: ([1,3,5], 3, natural order)                -> [1,3,3,5]
    //          ([1,-4,9], 4, order by absolute value)     -> [1,-4,4,9]
    // ---------------------------------------------------------------
    public static List<Integer> insertSorted(List<Integer> sorted, int value, Comparator<Integer> order) {
        List<Integer> res = new ArrayList<>(sorted.size() + 1);
        int i = 0;
        while (i < sorted.size() && order.compare(sorted.get(i), value) <= 0) {
            res.add(sorted.get(i++));
        }
        res.add(value);
        while (i < sorted.size()) {
            res.add(sorted.get(i++));
        }
        return res;
    }

    // ---------------------------------------------------------------
    // Challenge 11: shortestAndLongest
    // The list is never empty. Return a list with two words:
    //   [the shortest word, the longest word]
    // If several words are the shortest, take the first in alphabetical (normal
    // text) order. If several are the longest, take the LAST in alphabetical order.
    //
    // Example: [bb, aa, c, d, cc] -> [c, cc]
    // ---------------------------------------------------------------
    public static List<String> shortestAndLongest(List<String> words) {
        Comparator<String> order = Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder());
        return List.of(Collections.min(words, order), Collections.max(words, order));
    }

    public static List<String> shortestAndLongestExtended(List<String> words) {
        String min = words.stream().min(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder())).get();
        String max = words.stream().max(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder())).get();
        List<String> res = new ArrayList<>();
        res.add(min);
        res.add(max);
        return res;
    }

    // ---------------------------------------------------------------
    // Challenge 12: oneWordPerLength
    // Return one word for each different length: the FIRST word of that length
    // in the list. The result is ordered by length, shortest first.
    //
    // Example: [bb, a, cc, dd, e, fff] -> [a, bb, fff]
    // ---------------------------------------------------------------
    public static List<String> oneWordPerLength(List<String> words) {
        TreeMap<Integer, String> byLength = new TreeMap<>();
        for (String s : words) {
            byLength.putIfAbsent(s.length(), s);
        }
        return new ArrayList<>(byLength.values());
    }

    public static List<String> oneWordPerLengthExtended(List<String> words) {
        List<String> sorted = words.stream().sorted(Comparator.comparingInt(String::length)).toList();
        Map<Integer, String> map = new LinkedHashMap<>();
        for (String s : sorted) {
            map.putIfAbsent(s.length(), s);
        }
        return new ArrayList<>(map.values());
    }

    // ---------------------------------------------------------------
    // Challenge 13: sortByFrequency
    // Return the DIFFERENT words ordered by how many times they appear in the
    // list, most frequent first. Ties: normal text order.
    //
    // Example: [b, a, b, c, a, b] -> [b, a, c]
    //          [x, y, x, y, z]    -> [x, y, z]
    // ---------------------------------------------------------------
    public static List<String> sortByFrequencyExtended(List<String> words) {
        Map<String, Long> freq = words.stream().collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
        ));
        return words.stream()
                .distinct()
                .sorted(Comparator.comparing((String s) -> freq.get(s), Comparator.reverseOrder())
                        .thenComparing(Comparator.naturalOrder()))
                .toList();
    }

    public static List<String> sortByFrequency(List<String> words) {
        Map<String, Long> freq = words.stream().collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
        ));
        List<String> result = new ArrayList<>(freq.keySet());
        result.sort(Comparator.comparing((String s) -> freq.get(s), Comparator.reverseOrder())
                .thenComparing(Comparator.naturalOrder()));
        return result;
    }

    // ---------------------------------------------------------------
    // Challenge 14: rankScores
    // Return an array with the rank of each score (same positions as the input).
    // The highest score has rank 1. Equal scores share the same rank, and the
    // next different score skips ranks:
    //   rank = 1 + (how many scores are strictly higher)
    // Scores can be any int; the array can have 100,000 items.
    //
    // Example: [50, 80, 80, 60] -> [4, 1, 1, 3]
    // ---------------------------------------------------------------
    public static int[] rankScores(int[] scores) {
        int n = scores.length;
        int[] sorted = scores.clone();
        Arrays.sort(sorted);
        int[] ranks = new int[n];
        for (int i = 0; i < n; i++) {
            int lo = 0;
            int hi = n;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (sorted[mid] <= scores[i]) lo = mid + 1;
                else hi = mid;
            }
            ranks[i] = n - lo + 1;
        }
        return ranks;
    }

    // ---------------------------------------------------------------
    // Challenge 15: lengthThenReverseAlphabetical
    // Return a Comparator for Strings: shorter words first; for the same length,
    // REVERSE text order (z before a). It must return 0 only for equal strings.
    //
    // Example: sorting [bb, a, c, ab, zz] with it -> [c, a, zz, bb, ab]
    // ---------------------------------------------------------------
    public static Comparator<String> lengthThenReverseAlphabetical() {
        return Comparator.comparing(String::length).thenComparing(Comparator.reverseOrder());
    }
}
