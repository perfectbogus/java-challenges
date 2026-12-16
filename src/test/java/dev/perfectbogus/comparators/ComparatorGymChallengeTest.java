package dev.perfectbogus.comparators;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class ComparatorGymChallengeTest {

    private static List<String> words(String... values) {
        return new ArrayList<>(Arrays.asList(values));
    }

    private static List<Integer> ints(Integer... values) {
        return new ArrayList<>(Arrays.asList(values));
    }

    private static CpPerson person(String name, int age, String city) {
        return new CpPerson(name, age, city);
    }

    private static final Comparator<Integer> BY_ABS = Comparator.comparingInt(Math::abs);

    // ==========================================================
    // CHALLENGE 1: sortByLastLetter
    // ==========================================================
    @Nested
    class SortByLastLetterTests {
        @Test
        void testExample() {
            assertEquals(words("cab", "apple", "kite", "bat"),
                    ComparatorGymChallenge.sortByLastLetter(words("bat", "apple", "cab", "kite")));
        }

        @Test
        void testEmpty() {
            assertEquals(words(), ComparatorGymChallenge.sortByLastLetter(words()));
        }

        @Test
        void testSingle() {
            assertEquals(words("x"), ComparatorGymChallenge.sortByLastLetter(words("x")));
        }

        @Test
        void testOneLetterWords() {
            assertEquals(words("a", "b", "c"), ComparatorGymChallenge.sortByLastLetter(words("c", "a", "b")));
        }

        @Test
        void testOnlyTheLastLetterCounts() {
            assertEquals(words("zzza", "aaab"), ComparatorGymChallenge.sortByLastLetter(words("aaab", "zzza")));
        }

        @Test
        void testSameLastLetterKeepsOriginalOrder() {
            assertEquals(words("zebra", "a", "mama", "tea"),
                    ComparatorGymChallenge.sortByLastLetter(words("zebra", "a", "mama", "tea")));
            assertEquals(words("tea", "mama", "a", "zebra"),
                    ComparatorGymChallenge.sortByLastLetter(words("tea", "mama", "a", "zebra")));
        }

        @Test
        void testDoesNotUseTheWholeWordAsTieBreak() {
            assertEquals(words("bb", "ab"), ComparatorGymChallenge.sortByLastLetter(words("bb", "ab")));
        }

        @Test
        void testUppercaseBeforeLowercase() {
            assertEquals(words("abZ", "xa", "ab"), ComparatorGymChallenge.sortByLastLetter(words("xa", "abZ", "ab")));
        }

        @Test
        void testDigitsAndSymbols() {
            assertEquals(words("c!", "a1", "b9"), ComparatorGymChallenge.sortByLastLetter(words("c!", "b9", "a1")));
        }

        @Test
        void testOriginalIsNotModified() {
            List<String> original = words("b", "a");
            ComparatorGymChallenge.sortByLastLetter(original);
            assertEquals(words("b", "a"), original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<String> input = new ArrayList<>();
            for (int i = 0; i < n; i++) input.add("w" + i + (char) ('a' + (i * 7) % 26));
            List<String> result = ComparatorGymChallenge.sortByLastLetter(input);
            assertEquals(n, result.size());
            for (int i = 1; i < n; i++) {
                String p = result.get(i - 1);
                String q = result.get(i);
                assertTrue(p.charAt(p.length() - 1) <= q.charAt(q.length() - 1));
            }
            List<String> sameLetter = new ArrayList<>();
            for (String w : result) if (w.endsWith("a")) sameLetter.add(w);
            List<String> expectedA = new ArrayList<>();
            for (String w : input) if (w.endsWith("a")) expectedA.add(w);
            assertEquals(expectedA, sameLetter);
        }
    }

    // ==========================================================
    // CHALLENGE 2: sortByVowelCount
    // ==========================================================
    @Nested
    class SortByVowelCountTests {
        @Test
        void testExample() {
            assertEquals(words("sky", "a", "tree", "banana", "queue"),
                    ComparatorGymChallenge.sortByVowelCount(words("sky", "banana", "tree", "a", "queue")));
        }

        @Test
        void testEmpty() {
            assertEquals(words(), ComparatorGymChallenge.sortByVowelCount(words()));
        }

        @Test
        void testSingle() {
            assertEquals(words("hello"), ComparatorGymChallenge.sortByVowelCount(words("hello")));
        }

        @Test
        void testFewerVowelsFirst() {
            assertEquals(words("zzz", "zaz", "zaa"),
                    ComparatorGymChallenge.sortByVowelCount(words("zaa", "zzz", "zaz")));
        }

        @Test
        void testVowelCountBeatsAlphabet() {
            assertEquals(words("xyz", "aaa"), ComparatorGymChallenge.sortByVowelCount(words("aaa", "xyz")));
            assertEquals(words("zz", "ab"), ComparatorGymChallenge.sortByVowelCount(words("ab", "zz")));
        }

        @Test
        void testTiesAlphabetical() {
            assertEquals(words("bab", "cac", "dad"),
                    ComparatorGymChallenge.sortByVowelCount(words("dad", "bab", "cac")));
        }

        @Test
        void testTieIsNormalTextOrder() {
            assertEquals(words("Zeta", "alfa", "beta"),
                    ComparatorGymChallenge.sortByVowelCount(words("beta", "Zeta", "alfa")));
        }

        @Test
        void testUppercaseVowelsCount() {
            assertEquals(words("xyz", "Ab", "AEI"), ComparatorGymChallenge.sortByVowelCount(words("AEI", "Ab", "xyz")));
            assertEquals(words("bcd", "bAd", "bAU"),
                    ComparatorGymChallenge.sortByVowelCount(words("bAU", "bAd", "bcd")));
        }

        @Test
        void testAllFiveVowels() {
            assertEquals(words("b", "bou", "aeiou"),
                    ComparatorGymChallenge.sortByVowelCount(words("aeiou", "bou", "b")));
        }

        @Test
        void testEveryVowelCounts() {
            assertEquals(words("ab", "ii"), ComparatorGymChallenge.sortByVowelCount(words("ii", "ab")));
            assertEquals(words("ab", "oo"), ComparatorGymChallenge.sortByVowelCount(words("oo", "ab")));
            assertEquals(words("ab", "ee"), ComparatorGymChallenge.sortByVowelCount(words("ee", "ab")));
            assertEquals(words("ab", "uu"), ComparatorGymChallenge.sortByVowelCount(words("uu", "ab")));
            assertEquals(words("ab", "II"), ComparatorGymChallenge.sortByVowelCount(words("II", "ab")));
            assertEquals(words("ab", "OO"), ComparatorGymChallenge.sortByVowelCount(words("OO", "ab")));
        }

        @Test
        void testYIsNotAVowel() {
            assertEquals(words("my", "a"), ComparatorGymChallenge.sortByVowelCount(words("a", "my")));
        }

        @Test
        void testEqualWordsStayTogether() {
            assertEquals(words("b", "b", "a"), ComparatorGymChallenge.sortByVowelCount(words("b", "a", "b")));
        }

        @Test
        void testOriginalIsNotModified() {
            List<String> original = words("aa", "b");
            ComparatorGymChallenge.sortByVowelCount(original);
            assertEquals(words("aa", "b"), original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            String[] pool = {"", "a", "ae", "aei", "aeio"};
            List<String> input = new ArrayList<>();
            for (int i = 0; i < n; i++) input.add("x" + pool[i % 5] + String.format("%06d", (i * 7919) % n));
            List<String> result = ComparatorGymChallenge.sortByVowelCount(input);
            assertEquals(n, result.size());
            for (int i = 1; i < n; i++) {
                int p = result.get(i - 1).replaceAll("[^aeiou]", "").length();
                int q = result.get(i).replaceAll("[^aeiou]", "").length();
                assertTrue(p <= q);
            }
        }
    }

    // ==========================================================
    // CHALLENGE 3: sortByDigitSum
    // ==========================================================
    @Nested
    class SortByDigitSumTests {
        @Test
        void testExample() {
            assertEquals(ints(100, -3, 3, 12, 21, 19),
                    ComparatorGymChallenge.sortByDigitSum(ints(19, 3, 12, 21, -3, 100)));
        }

        @Test
        void testEmpty() {
            assertEquals(ints(), ComparatorGymChallenge.sortByDigitSum(ints()));
        }

        @Test
        void testExampleExtended() {
            assertEquals(ints(100, -3, 3, 12, 21, 19),
                    ComparatorGymChallenge.sortByDigitSumExtended(ints(19, 3, 12, 21, -3, 100)));
        }

        @Test
        void testEmptyExtended() {
            assertEquals(ints(), ComparatorGymChallenge.sortByDigitSumExtended(ints()));
        }

        @Test
        void testSingle() {
            assertEquals(ints(7), ComparatorGymChallenge.sortByDigitSum(ints(7)));
        }

        @Test
        void testBySum() {
            assertEquals(ints(10, 11, 22, 99), ComparatorGymChallenge.sortByDigitSum(ints(99, 22, 10, 11)));
        }

        @Test
        void testSumBeatsValue() {
            assertEquals(ints(1000, 2), ComparatorGymChallenge.sortByDigitSum(ints(2, 1000)));
        }

        @Test
        void testTiesSmallerNumberFirst() {
            assertEquals(ints(3, 12, 21, 30, 111), ComparatorGymChallenge.sortByDigitSum(ints(111, 30, 21, 12, 3)));
        }

        @Test
        void testNegativeNumbersUseTheirDigits() {
            assertEquals(ints(-10, -11, 2), ComparatorGymChallenge.sortByDigitSum(ints(-11, 2, -10)));
            assertEquals(ints(-20, -2, 2, 11), ComparatorGymChallenge.sortByDigitSum(ints(11, -2, 2, -20)));
        }

        @Test
        void testZero() {
            assertEquals(ints(0, 1), ComparatorGymChallenge.sortByDigitSum(ints(1, 0)));
        }

        @Test
        void testTieWithNegativesUsesTheValue() {
            assertEquals(ints(-30, -3, 3, 30), ComparatorGymChallenge.sortByDigitSum(ints(3, 30, -3, -30)));
        }

        @Test
        void testMinValue() {
            // digit sum of 2147483648 is 47, of 2147483647 is 46
            assertEquals(ints(5, Integer.MAX_VALUE, Integer.MIN_VALUE),
                    ComparatorGymChallenge.sortByDigitSum(ints(Integer.MIN_VALUE, 5, Integer.MAX_VALUE)));
        }

        @Test
        void testDuplicates() {
            assertEquals(ints(2, 2, 11, 11), ComparatorGymChallenge.sortByDigitSum(ints(11, 2, 11, 2)));
        }

        @Test
        void testOriginalIsNotModified() {
            List<Integer> original = ints(99, 1);
            ComparatorGymChallenge.sortByDigitSum(original);
            assertEquals(ints(99, 1), original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<Integer> input = new ArrayList<>();
            for (int i = 0; i < n; i++) input.add(i * 37 % 1000003 - 400000);
            List<Integer> result = ComparatorGymChallenge.sortByDigitSum(input);
            assertEquals(n, result.size());
            for (int i = 1; i < n; i++) {
                int p = result.get(i - 1);
                int q = result.get(i);
                int sp = digits(p);
                int sq = digits(q);
                assertTrue(sp < sq || (sp == sq && p <= q));
            }
        }

        private int digits(int value) {
            long v = Math.abs((long) value);
            int sum = 0;
            while (v > 0) {
                sum += (int) (v % 10);
                v /= 10;
            }
            return sum;
        }
    }

    // ==========================================================
    // CHALLENGE 4: sortPeople
    // ==========================================================
    @Nested
    class SortPeopleTests {
        @Test
        void testExample() {
            CpPerson ana = person("ana", 30, "Paris");
            CpPerson bob = person("bob", 25, "paris");
            CpPerson cy = person("cy", 30, "Berlin");
            CpPerson dan = person("dan", 30, "PARIS");
            assertEquals(List.of(cy, ana, dan, bob),
                    ComparatorGymChallenge.sortPeople(new ArrayList<>(List.of(ana, bob, cy, dan))));
        }

        @Test
        void testEmpty() {
            assertEquals(List.of(), ComparatorGymChallenge.sortPeople(new ArrayList<>()));
        }

        @Test
        void testSingle() {
            CpPerson a = person("a", 1, "x");
            assertEquals(List.of(a), ComparatorGymChallenge.sortPeople(new ArrayList<>(List.of(a))));
        }

        @Test
        void testCityOrder() {
            CpPerson a = person("a", 20, "Madrid");
            CpPerson b = person("b", 20, "Berlin");
            CpPerson c = person("c", 20, "Oslo");
            assertEquals(List.of(b, a, c), ComparatorGymChallenge.sortPeople(new ArrayList<>(List.of(a, b, c))));
        }

        @Test
        void testCityIgnoresCase() {
            CpPerson upper = person("a", 20, "Zurich");
            CpPerson lower = person("b", 20, "amsterdam");
            CpPerson mixed = person("c", 20, "Berlin");
            assertEquals(List.of(lower, mixed, upper),
                    ComparatorGymChallenge.sortPeople(new ArrayList<>(List.of(upper, lower, mixed))));
        }

        @Test
        void testCityBeatsAge() {
            CpPerson young = person("a", 10, "Athens");
            CpPerson old = person("b", 90, "Zagreb");
            assertEquals(List.of(young, old), ComparatorGymChallenge.sortPeople(new ArrayList<>(List.of(old, young))));
        }

        @Test
        void testSameCityOlderFirst() {
            CpPerson a = person("a", 20, "Rome");
            CpPerson b = person("b", 50, "Rome");
            CpPerson c = person("c", 35, "Rome");
            assertEquals(List.of(b, c, a), ComparatorGymChallenge.sortPeople(new ArrayList<>(List.of(a, b, c))));
        }

        @Test
        void testSameCityDifferentCaseCountsAsSame() {
            CpPerson a = person("a", 20, "Rome");
            CpPerson b = person("b", 50, "ROME");
            assertEquals(List.of(b, a), ComparatorGymChallenge.sortPeople(new ArrayList<>(List.of(a, b))));
        }

        @Test
        void testAgeBeatsName() {
            CpPerson zed = person("zed", 40, "Rome");
            CpPerson amy = person("amy", 30, "Rome");
            assertEquals(List.of(zed, amy), ComparatorGymChallenge.sortPeople(new ArrayList<>(List.of(amy, zed))));
        }

        @Test
        void testNameOnSameCityAndAge() {
            CpPerson a = person("amy", 30, "Rome");
            CpPerson b = person("bob", 30, "rome");
            CpPerson c = person("cat", 30, "ROME");
            assertEquals(List.of(a, b, c), ComparatorGymChallenge.sortPeople(new ArrayList<>(List.of(c, a, b))));
        }

        @Test
        void testNameIsNormalTextOrder() {
            CpPerson upper = person("Zed", 30, "Rome");
            CpPerson lower = person("amy", 30, "Rome");
            assertEquals(List.of(upper, lower),
                    ComparatorGymChallenge.sortPeople(new ArrayList<>(List.of(lower, upper))));
        }

        @Test
        void testFullyEqualKeepsOriginalOrder() {
            CpPerson first = person("same", 30, "Rome");
            CpPerson second = person("same", 30, "ROME");
            CpPerson early = person("zed", 1, "Athens");
            List<CpPerson> result = ComparatorGymChallenge.sortPeople(new ArrayList<>(List.of(first, second, early)));
            assertEquals(List.of(early, first, second), result);
            assertTrue(result.get(1) == first);
            assertTrue(result.get(2) == second);
        }

        @Test
        void testExtremeAges() {
            CpPerson min = person("a", Integer.MIN_VALUE, "x");
            CpPerson max = person("b", Integer.MAX_VALUE, "x");
            assertEquals(List.of(max, min), ComparatorGymChallenge.sortPeople(new ArrayList<>(List.of(min, max))));
        }

        @Test
        void testOriginalIsNotModified() {
            List<CpPerson> original = new ArrayList<>(List.of(person("b", 1, "z"), person("a", 1, "a")));
            List<CpPerson> copy = new ArrayList<>(original);
            ComparatorGymChallenge.sortPeople(original);
            assertEquals(copy, original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<CpPerson> input = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                String city = (i % 2 == 0 ? "City" : "city") + String.format("%03d", i % 100);
                input.add(person(String.format("p%06d", i), 20 + i % 50, city));
            }
            Collections.shuffle(input, new Random(1));
            List<CpPerson> result = ComparatorGymChallenge.sortPeople(input);
            assertEquals(n, result.size());
            for (int i = 1; i < n; i++) {
                CpPerson p = result.get(i - 1);
                CpPerson q = result.get(i);
                int byCity = p.city().compareToIgnoreCase(q.city());
                assertTrue(byCity < 0 || (byCity == 0 && (p.age() > q.age()
                        || (p.age() == q.age() && p.name().compareTo(q.name()) <= 0))));
            }
        }
    }

    // ==========================================================
    // CHALLENGE 5: sortNullsLast
    // ==========================================================
    @Nested
    class SortNullsLastTests {
        @Test
        void testExample() {
            assertEquals(words("a", "c", "Ab", "bb", null, null),
                    ComparatorGymChallenge.sortNullsLast(words("bb", null, "a", "Ab", null, "c")));
        }

        @Test
        void testEmpty() {
            assertEquals(words(), ComparatorGymChallenge.sortNullsLast(words()));
        }

        @Test
        void testOnlyNulls() {
            assertEquals(words(null, null, null), ComparatorGymChallenge.sortNullsLast(words(null, null, null)));
        }

        @Test
        void testNoNulls() {
            assertEquals(words("a", "bb", "ccc"), ComparatorGymChallenge.sortNullsLast(words("ccc", "a", "bb")));
        }

        @Test
        void testNullAtTheStartGoesLast() {
            assertEquals(words("a", null), ComparatorGymChallenge.sortNullsLast(words(null, "a")));
        }

        @Test
        void testNullInTheMiddleGoesLast() {
            assertEquals(words("a", "b", null), ComparatorGymChallenge.sortNullsLast(words("b", null, "a")));
        }

        @Test
        void testLengthFirst() {
            assertEquals(words("z", "aa", "abc"), ComparatorGymChallenge.sortNullsLast(words("abc", "aa", "z")));
        }

        @Test
        void testTextOrderOnSameLength() {
            assertEquals(words("ant", "bee", "cat"), ComparatorGymChallenge.sortNullsLast(words("cat", "ant", "bee")));
        }

        @Test
        void testTextOrderIsNormalOrder() {
            assertEquals(words("Zed", "app"), ComparatorGymChallenge.sortNullsLast(words("app", "Zed")));
        }

        @Test
        void testEmptyStringIsNotNull() {
            assertEquals(words("", "a", null), ComparatorGymChallenge.sortNullsLast(words(null, "a", "")));
        }

        @Test
        void testDuplicates() {
            assertEquals(words("a", "a", "bb", null),
                    ComparatorGymChallenge.sortNullsLast(words("bb", null, "a", "a")));
        }

        @Test
        void testOriginalIsNotModified() {
            List<String> original = words(null, "b", "a");
            ComparatorGymChallenge.sortNullsLast(original);
            assertEquals(words(null, "b", "a"), original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<String> input = new ArrayList<>();
            for (int i = 0; i < n; i++) input.add(i % 10 == 0 ? null : "w" + (i * 31 % 1000) + "x" + i);
            List<String> result = ComparatorGymChallenge.sortNullsLast(input);
            assertEquals(n, result.size());
            for (int i = 0; i < n / 10; i++) assertNull(result.get(n - 1 - i));
            for (int i = 1; i < n - n / 10; i++) {
                String p = result.get(i - 1);
                String q = result.get(i);
                assertNotNull(q);
                assertTrue(p.length() < q.length() || (p.length() == q.length() && p.compareTo(q) <= 0));
            }
        }
    }

    // ==========================================================
    // CHALLENGE 6: sortKeysByValue
    // ==========================================================
    @Nested
    class SortKeysByValueTests {
        private Map<String, Integer> map(Object... keyValues) {
            Map<String, Integer> m = new LinkedHashMap<>();
            for (int i = 0; i < keyValues.length; i += 2) m.put((String) keyValues[i], (Integer) keyValues[i + 1]);
            return m;
        }

        @Test
        void testExample() {
            assertEquals(words("d", "b", "a", "c"),
                    ComparatorGymChallenge.sortKeysByValue(map("a", 2, "b", 5, "c", 2, "d", 9)));
        }

        @Test
        void testEmpty() {
            assertEquals(words(), ComparatorGymChallenge.sortKeysByValue(new HashMap<>()));
        }

        @Test
        void testSingle() {
            assertEquals(words("x"), ComparatorGymChallenge.sortKeysByValue(map("x", 1)));
        }

        @Test
        void testBiggestFirst() {
            assertEquals(words("c", "b", "a"), ComparatorGymChallenge.sortKeysByValue(map("a", 1, "b", 2, "c", 3)));
        }

        @Test
        void testValueBeatsKey() {
            assertEquals(words("z", "a"), ComparatorGymChallenge.sortKeysByValue(map("a", 1, "z", 100)));
        }

        @Test
        void testTiesKeyAscending() {
            assertEquals(words("a", "b", "c"), ComparatorGymChallenge.sortKeysByValue(map("c", 7, "a", 7, "b", 7)));
        }

        @Test
        void testTieKeysInNormalTextOrder() {
            assertEquals(words("Zed", "apple"), ComparatorGymChallenge.sortKeysByValue(map("apple", 1, "Zed", 1)));
        }

        @Test
        void testNegativeValues() {
            assertEquals(words("b", "a", "c"), ComparatorGymChallenge.sortKeysByValue(map("a", -1, "b", 0, "c", -5)));
        }

        @Test
        void testExtremeValuesDoNotOverflow() {
            assertEquals(words("max", "zero", "min"), ComparatorGymChallenge.sortKeysByValue(
                    map("min", Integer.MIN_VALUE, "zero", 0, "max", Integer.MAX_VALUE)));
        }

        @Test
        void testExtremeValuesInEveryOrder() {
            String[][] orders = {{"min", "zero", "max"}, {"min", "max", "zero"}, {"zero", "min", "max"},
                    {"zero", "max", "min"}, {"max", "min", "zero"}, {"max", "zero", "min"}};
            for (String[] order : orders) {
                Map<String, Integer> m = new LinkedHashMap<>();
                for (String key : order) {
                    m.put(key, key.equals("min") ? Integer.MIN_VALUE : key.equals("max") ? Integer.MAX_VALUE : 0);
                }
                assertEquals(words("max", "zero", "min"), ComparatorGymChallenge.sortKeysByValue(m));
            }
            assertEquals(words("max", "min"), ComparatorGymChallenge.sortKeysByValue(
                    map("min", Integer.MIN_VALUE, "max", Integer.MAX_VALUE)));
            assertEquals(words("max", "min"), ComparatorGymChallenge.sortKeysByValue(
                    map("max", Integer.MAX_VALUE, "min", Integer.MIN_VALUE)));
        }

        @Test
        void testWorksWithAHashMap() {
            Map<String, Integer> m = new HashMap<>();
            m.put("pear", 3);
            m.put("apple", 3);
            m.put("fig", 10);
            assertEquals(words("fig", "apple", "pear"), ComparatorGymChallenge.sortKeysByValue(m));
        }

        @Test
        void testMapIsNotModified() {
            Map<String, Integer> m = map("a", 1, "b", 2);
            ComparatorGymChallenge.sortKeysByValue(m);
            assertEquals(2, m.size());
            assertEquals(1, m.get("a"));
            assertEquals(2, m.get("b"));
        }

        @Test
        void testBigMap() {
            int n = 100000;
            Map<String, Integer> m = new HashMap<>();
            for (int i = 0; i < n; i++) m.put(String.format("k%06d", i), i / 3);
            List<String> result = ComparatorGymChallenge.sortKeysByValue(m);
            assertEquals(n, result.size());
            for (int i = 1; i < n; i++) {
                int p = m.get(result.get(i - 1));
                int q = m.get(result.get(i));
                assertTrue(p > q || (p == q && result.get(i - 1).compareTo(result.get(i)) < 0));
            }
        }
    }

    // ==========================================================
    // CHALLENGE 7: argsort
    // ==========================================================
    @Nested
    class ArgsortTests {
        @Test
        void testExample() {
            assertArrayEquals(new int[]{1, 3, 2, 0}, ComparatorGymChallenge.argsort(new int[]{30, 10, 20, 10}));
        }

        @Test
        void testEmpty() {
            assertArrayEquals(new int[0], ComparatorGymChallenge.argsort(new int[0]));
        }

        @Test
        void testSingle() {
            assertArrayEquals(new int[]{0}, ComparatorGymChallenge.argsort(new int[]{42}));
        }

        @Test
        void testAlreadySorted() {
            assertArrayEquals(new int[]{0, 1, 2}, ComparatorGymChallenge.argsort(new int[]{1, 2, 3}));
        }

        @Test
        void testReverse() {
            assertArrayEquals(new int[]{2, 1, 0}, ComparatorGymChallenge.argsort(new int[]{3, 2, 1}));
        }

        @Test
        void testEqualValuesSmallerIndexFirst() {
            assertArrayEquals(new int[]{0, 1, 2, 3}, ComparatorGymChallenge.argsort(new int[]{5, 5, 5, 5}));
            assertArrayEquals(new int[]{1, 3, 0, 2}, ComparatorGymChallenge.argsort(new int[]{9, 1, 9, 1}));
        }

        @Test
        void testNegativeValues() {
            assertArrayEquals(new int[]{2, 0, 1}, ComparatorGymChallenge.argsort(new int[]{-1, 0, -5}));
        }

        @Test
        void testExtremeValuesDoNotOverflow() {
            assertArrayEquals(new int[]{1, 2, 0},
                    ComparatorGymChallenge.argsort(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE, 0}));
            assertArrayEquals(new int[]{0, 1},
                    ComparatorGymChallenge.argsort(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}));
        }

        @Test
        void testValuesAreNotChanged() {
            int[] values = {3, 1, 2};
            ComparatorGymChallenge.argsort(values);
            assertArrayEquals(new int[]{3, 1, 2}, values);
        }

        @Test
        void testIndexesGiveTheSortedValues() {
            int[] values = {8, 3, 9, 3, 1, 7};
            int[] idx = ComparatorGymChallenge.argsort(values);
            assertEquals(6, idx.length);
            int[] sortedValues = new int[6];
            for (int i = 0; i < 6; i++) sortedValues[i] = values[idx[i]];
            assertArrayEquals(new int[]{1, 3, 3, 7, 8, 9}, sortedValues);
            assertArrayEquals(new int[]{4, 1, 3, 5, 0, 2}, idx);
        }

        @Test
        void testBigArray() {
            int n = 100000;
            int[] values = new int[n];
            Random random = new Random(2);
            for (int i = 0; i < n; i++) values[i] = random.nextInt(1000) - 500;
            int[] idx = ComparatorGymChallenge.argsort(values);
            assertEquals(n, idx.length);
            boolean[] used = new boolean[n];
            for (int i = 0; i < n; i++) {
                assertFalse(used[idx[i]]);
                used[idx[i]] = true;
                if (i > 0) {
                    int p = values[idx[i - 1]];
                    int q = values[idx[i]];
                    assertTrue(p < q || (p == q && idx[i - 1] < idx[i]));
                }
            }
        }

        @Test
        void testBigArrayAllEqual() {
            int n = 100000;
            int[] idx = ComparatorGymChallenge.argsort(new int[n]);
            for (int i = 0; i < n; i++) assertEquals(i, idx[i]);
        }
    }

    // ==========================================================
    // CHALLENGE 8: topK
    // ==========================================================
    @Nested
    class TopKTests {
        @Test
        void testExamples() {
            assertEquals(ints(9, 9, 7), ComparatorGymChallenge.topK(ints(5, 1, 9, 3, 9, 7), 3));
            assertEquals(ints(), ComparatorGymChallenge.topK(ints(5, 1), 0));
        }

        @Test
        void testEmpty() {
            assertEquals(ints(), ComparatorGymChallenge.topK(ints(), 0));
        }

        @Test
        void testOne() {
            assertEquals(ints(9), ComparatorGymChallenge.topK(ints(5, 1, 9, 3), 1));
        }

        @Test
        void testAll() {
            assertEquals(ints(5, 3, 1), ComparatorGymChallenge.topK(ints(3, 1, 5), 3));
        }

        @Test
        void testBiggestFirst() {
            assertEquals(ints(10, 8, 6), ComparatorGymChallenge.topK(ints(6, 10, 2, 8, 4), 3));
        }

        @Test
        void testDuplicatesCountSeparately() {
            assertEquals(ints(7, 7, 7), ComparatorGymChallenge.topK(ints(7, 1, 7, 2, 7, 3), 3));
            assertEquals(ints(7, 7, 7, 3), ComparatorGymChallenge.topK(ints(7, 1, 7, 2, 7, 3), 4));
        }

        @Test
        void testNegativeNumbers() {
            assertEquals(ints(0, -1), ComparatorGymChallenge.topK(ints(-5, -1, 0, -9), 2));
        }

        @Test
        void testExtremeValues() {
            assertEquals(ints(Integer.MAX_VALUE, 0, Integer.MIN_VALUE),
                    ComparatorGymChallenge.topK(ints(0, Integer.MIN_VALUE, Integer.MAX_VALUE), 3));
        }

        @Test
        void testOriginalIsNotModified() {
            List<Integer> original = ints(3, 1, 2);
            ComparatorGymChallenge.topK(original, 2);
            assertEquals(ints(3, 1, 2), original);
        }

        @Test
        void testResultSize() {
            for (int k = 0; k <= 5; k++) {
                assertEquals(k, ComparatorGymChallenge.topK(ints(5, 4, 3, 2, 1), k).size());
            }
        }

        @Test
        void testBigListSmallK() {
            int n = 100000;
            List<Integer> input = new ArrayList<>();
            for (int i = 0; i < n; i++) input.add(i);
            Collections.shuffle(input, new Random(3));
            assertEquals(ints(99999, 99998, 99997, 99996, 99995), ComparatorGymChallenge.topK(input, 5));
        }

        @Test
        void testBigListBigK() {
            int n = 100000;
            List<Integer> input = new ArrayList<>();
            for (int i = 0; i < n; i++) input.add(i % 1000);
            Collections.shuffle(input, new Random(4));
            List<Integer> result = ComparatorGymChallenge.topK(input, n);
            assertEquals(n, result.size());
            for (int i = 1; i < n; i++) assertTrue(result.get(i - 1) >= result.get(i));
            assertEquals(999, result.get(0));
            assertEquals(0, result.get(n - 1));
        }
    }

    // ==========================================================
    // CHALLENGE 9: mergeSorted
    // ==========================================================
    @Nested
    class MergeSortedTests {
        private final Comparator<Integer> natural = Comparator.naturalOrder();

        @Test
        void testExamples() {
            assertEquals(ints(1, 2, 4, 4, 9, 10),
                    ComparatorGymChallenge.mergeSorted(ints(1, 4, 9), ints(2, 4, 10), natural));
            assertEquals(ints(1, -4, 4, 9, -9),
                    ComparatorGymChallenge.mergeSorted(ints(1, -4, 9), ints(4, -9), BY_ABS));
        }

        @Test
        void testBothEmpty() {
            assertEquals(ints(), ComparatorGymChallenge.mergeSorted(ints(), ints(), natural));
        }

        @Test
        void testFirstEmpty() {
            assertEquals(ints(1, 2), ComparatorGymChallenge.mergeSorted(ints(), ints(1, 2), natural));
        }

        @Test
        void testSecondEmpty() {
            assertEquals(ints(1, 2), ComparatorGymChallenge.mergeSorted(ints(1, 2), ints(), natural));
        }

        @Test
        void testAllOfAFirst() {
            assertEquals(ints(1, 2, 3, 4), ComparatorGymChallenge.mergeSorted(ints(1, 2), ints(3, 4), natural));
        }

        @Test
        void testAllOfBFirst() {
            assertEquals(ints(1, 2, 3, 4), ComparatorGymChallenge.mergeSorted(ints(3, 4), ints(1, 2), natural));
        }

        @Test
        void testInterleaved() {
            assertEquals(ints(1, 2, 3, 4, 5, 6),
                    ComparatorGymChallenge.mergeSorted(ints(1, 3, 5), ints(2, 4, 6), natural));
        }

        @Test
        void testDifferentLengths() {
            assertEquals(ints(1, 2, 3, 4, 5, 6, 7),
                    ComparatorGymChallenge.mergeSorted(ints(2), ints(1, 3, 4, 5, 6, 7), natural));
        }

        @Test
        void testUsesTheGivenOrderNotTheNaturalOne() {
            assertEquals(ints(9, 8, 5, 3, 2, 1),
                    ComparatorGymChallenge.mergeSorted(ints(9, 5, 2), ints(8, 3, 1), Comparator.reverseOrder()));
        }

        @Test
        void testEqualItemsFromAGoFirst() {
            assertEquals(ints(-3, 3, 3, -3), ComparatorGymChallenge.mergeSorted(ints(-3, 3), ints(3, -3), BY_ABS));
            assertEquals(ints(3, -3, -3, 3), ComparatorGymChallenge.mergeSorted(ints(3, -3), ints(-3, 3), BY_ABS));
        }

        @Test
        void testExtremeValues() {
            assertEquals(ints(Integer.MIN_VALUE, 0, Integer.MAX_VALUE, Integer.MAX_VALUE),
                    ComparatorGymChallenge.mergeSorted(ints(Integer.MIN_VALUE, Integer.MAX_VALUE),
                            ints(0, Integer.MAX_VALUE), natural));
        }

        @Test
        void testOriginalsAreNotModified() {
            List<Integer> a = ints(1, 3);
            List<Integer> b = ints(2);
            ComparatorGymChallenge.mergeSorted(a, b, natural);
            assertEquals(ints(1, 3), a);
            assertEquals(ints(2), b);
        }

        @Test
        void testBigLists() {
            int n = 100000;
            List<Integer> a = new ArrayList<>();
            List<Integer> b = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                a.add(2 * i);
                b.add(2 * i + 1);
            }
            List<Integer> result = ComparatorGymChallenge.mergeSorted(a, b, natural);
            assertEquals(2 * n, result.size());
            for (int i = 0; i < 2 * n; i++) assertEquals(i, result.get(i));
        }
    }

    // ==========================================================
    // CHALLENGE 10: insertSorted
    // ==========================================================
    @Nested
    class InsertSortedTests {
        private final Comparator<Integer> natural = Comparator.naturalOrder();

        @Test
        void testExamples() {
            assertEquals(ints(1, 3, 3, 5), ComparatorGymChallenge.insertSorted(ints(1, 3, 5), 3, natural));
            assertEquals(ints(1, -4, 4, 9), ComparatorGymChallenge.insertSorted(ints(1, -4, 9), 4, BY_ABS));
        }

        @Test
        void testIntoEmpty() {
            assertEquals(ints(7), ComparatorGymChallenge.insertSorted(ints(), 7, natural));
        }

        @Test
        void testAtTheStart() {
            assertEquals(ints(0, 1, 2), ComparatorGymChallenge.insertSorted(ints(1, 2), 0, natural));
        }

        @Test
        void testAtTheEnd() {
            assertEquals(ints(1, 2, 3), ComparatorGymChallenge.insertSorted(ints(1, 2), 3, natural));
        }

        @Test
        void testInTheMiddle() {
            assertEquals(ints(1, 2, 3, 4, 5), ComparatorGymChallenge.insertSorted(ints(1, 2, 4, 5), 3, natural));
        }

        @Test
        void testAfterAllEqualItems() {
            assertEquals(ints(-3, 3, -3, 3, 5), ComparatorGymChallenge.insertSorted(ints(-3, 3, -3, 5), 3, BY_ABS));
            assertEquals(ints(3, 3, 3, 3), ComparatorGymChallenge.insertSorted(ints(3, 3, 3), 3, natural));
        }

        @Test
        void testInsertedAfterEqualsNotBefore() {
            List<Integer> result = ComparatorGymChallenge.insertSorted(ints(2, -2), 2, BY_ABS);
            assertEquals(ints(2, -2, 2), result);
        }

        @Test
        void testUsesTheGivenOrder() {
            assertEquals(ints(9, 5, 5, 1),
                    ComparatorGymChallenge.insertSorted(ints(9, 5, 1), 5, Comparator.reverseOrder()));
            assertEquals(ints(9, 6, 5, 1),
                    ComparatorGymChallenge.insertSorted(ints(9, 5, 1), 6, Comparator.reverseOrder()));
        }

        @Test
        void testExtremeValues() {
            assertEquals(ints(Integer.MIN_VALUE, 0, Integer.MAX_VALUE),
                    ComparatorGymChallenge.insertSorted(ints(Integer.MIN_VALUE, Integer.MAX_VALUE), 0, natural));
            assertEquals(ints(Integer.MIN_VALUE, 0, Integer.MAX_VALUE),
                    ComparatorGymChallenge.insertSorted(ints(0, Integer.MAX_VALUE), Integer.MIN_VALUE, natural));
        }

        @Test
        void testOriginalIsNotModified() {
            List<Integer> original = ints(1, 3);
            List<Integer> result = ComparatorGymChallenge.insertSorted(original, 2, natural);
            assertEquals(ints(1, 3), original);
            assertEquals(ints(1, 2, 3), result);
        }

        @Test
        void testEveryPosition() {
            List<Integer> base = ints(10, 20, 30, 40);
            assertEquals(ints(5, 10, 20, 30, 40), ComparatorGymChallenge.insertSorted(base, 5, natural));
            assertEquals(ints(10, 15, 20, 30, 40), ComparatorGymChallenge.insertSorted(base, 15, natural));
            assertEquals(ints(10, 20, 25, 30, 40), ComparatorGymChallenge.insertSorted(base, 25, natural));
            assertEquals(ints(10, 20, 30, 35, 40), ComparatorGymChallenge.insertSorted(base, 35, natural));
            assertEquals(ints(10, 20, 30, 40, 45), ComparatorGymChallenge.insertSorted(base, 45, natural));
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<Integer> sorted = new ArrayList<>();
            for (int i = 0; i < n; i++) sorted.add(2 * i);
            List<Integer> result = ComparatorGymChallenge.insertSorted(sorted, 100001, natural);
            assertEquals(n + 1, result.size());
            assertEquals(100001, result.get(50001));
            for (int i = 1; i <= n; i++) assertTrue(result.get(i - 1) <= result.get(i));
        }

        @Test
        void testManyInsertsKeepTheListSorted() {
            List<Integer> current = ints();
            Random random = new Random(5);
            for (int i = 0; i < 300; i++) current =
                    ComparatorGymChallenge.insertSorted(current, random.nextInt(100), natural);
            assertEquals(300, current.size());
            for (int i = 1; i < current.size(); i++) assertTrue(current.get(i - 1) <= current.get(i));
        }
    }

    // ==========================================================
    // CHALLENGE 11: shortestAndLongest
    // ==========================================================
    @Nested
    class ShortestAndLongestTests {
        @Test
        void testExample() {
            assertEquals(words("c", "cc"),
                    ComparatorGymChallenge.shortestAndLongest(words("bb", "aa", "c", "d", "cc")));
        }

        @Test
        void testSingleWord() {
            assertEquals(words("hello", "hello"), ComparatorGymChallenge.shortestAndLongest(words("hello")));
        }

        @Test
        void testExampleExtended() {
            assertEquals(words("c", "cc"),
                    ComparatorGymChallenge.shortestAndLongestExtended(words("bb", "aa", "c", "d", "cc")));
        }

        @Test
        void testSingleWordExtended() {
            assertEquals(words("hello", "hello"), ComparatorGymChallenge.shortestAndLongestExtended(words("hello")));
        }

        @Test
        void testShortestAndLongest() {
            assertEquals(words("fig", "banana"),
                    ComparatorGymChallenge.shortestAndLongest(words("apple", "fig", "banana", "kiwi")));
        }

        @Test
        void testShortestTieAlphabetical() {
            assertEquals("a", ComparatorGymChallenge.shortestAndLongest(words("c", "b", "a", "dd")).get(0));
            assertEquals("a", ComparatorGymChallenge.shortestAndLongest(words("a", "b", "c", "dd")).get(0));
        }

        @Test
        void testLongestTieLastAlphabetical() {
            assertEquals("cc", ComparatorGymChallenge.shortestAndLongest(words("aa", "cc", "bb", "d")).get(1));
            assertEquals("cc", ComparatorGymChallenge.shortestAndLongest(words("cc", "bb", "aa", "d")).get(1));
        }

        @Test
        void testAllSameLength() {
            assertEquals(words("aa", "cc"), ComparatorGymChallenge.shortestAndLongest(words("bb", "cc", "aa")));
        }

        @Test
        void testTieIsNormalTextOrder() {
            assertEquals(words("Zed", "app"), ComparatorGymChallenge.shortestAndLongest(words("app", "Zed")));
        }

        @Test
        void testLengthBeatsAlphabet() {
            assertEquals(words("z", "aaaa"), ComparatorGymChallenge.shortestAndLongest(words("aaaa", "z", "bb")));
        }

        @Test
        void testEmptyStringIsTheShortest() {
            assertEquals(words("", "abc"), ComparatorGymChallenge.shortestAndLongest(words("abc", "", "a")));
        }

        @Test
        void testDuplicates() {
            assertEquals(words("a", "bb"), ComparatorGymChallenge.shortestAndLongest(words("bb", "a", "bb", "a")));
        }

        @Test
        void testOriginalIsNotModified() {
            List<String> original = words("bb", "a", "ccc");
            ComparatorGymChallenge.shortestAndLongest(original);
            assertEquals(words("bb", "a", "ccc"), original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<String> input = new ArrayList<>();
            for (int i = 0; i < n; i++) input.add("x".repeat(2 + i % 5) + String.format("%06d", i));
            input.add("b");
            input.add("a");
            input.add("y".repeat(20) + "a");
            input.add("y".repeat(20) + "z");
            assertEquals(words("a", "y".repeat(20) + "z"), ComparatorGymChallenge.shortestAndLongest(input));
        }
    }

    // ==========================================================
    // CHALLENGE 12: oneWordPerLength
    // ==========================================================
    @Nested
    class OneWordPerLengthTests {
        @Test
        void testExample() {
            assertEquals(words("a", "bb", "fff"),
                    ComparatorGymChallenge.oneWordPerLength(words("bb", "a", "cc", "dd", "e", "fff")));
        }

        @Test
        void testEmpty() {
            assertEquals(words(), ComparatorGymChallenge.oneWordPerLength(words()));
        }

        @Test
        void testExampleExtended() {
            assertEquals(words("a", "bb", "fff"),
                    ComparatorGymChallenge.oneWordPerLengthExtended(words("bb", "a", "cc", "dd", "e", "fff")));
        }

        @Test
        void testEmptyExtended() {
            assertEquals(words(), ComparatorGymChallenge.oneWordPerLengthExtended(words()));
        }

        @Test
        void testSingle() {
            assertEquals(words("hello"), ComparatorGymChallenge.oneWordPerLength(words("hello")));
        }

        @Test
        void testAllDifferentLengths() {
            assertEquals(words("a", "bb", "ccc"), ComparatorGymChallenge.oneWordPerLength(words("ccc", "a", "bb")));
        }

        @Test
        void testAllSameLengthKeepsTheFirst() {
            assertEquals(words("zz"), ComparatorGymChallenge.oneWordPerLength(words("zz", "aa", "mm")));
        }

        @Test
        void testFirstOfEachLengthNotTheSmallest() {
            assertEquals(words("z", "yy", "xxx"),
                    ComparatorGymChallenge.oneWordPerLength(words("xxx", "yy", "z", "aaa", "bb", "a")));
        }

        @Test
        void testOrderedByLengthNotByAppearance() {
            assertEquals(words("a", "bb", "ccc"),
                    ComparatorGymChallenge.oneWordPerLength(words("ccc", "bb", "a", "ddd")));
        }

        @Test
        void testGapsInLengths() {
            assertEquals(words("a", "bbbbb", "cccccccc"),
                    ComparatorGymChallenge.oneWordPerLength(words("cccccccc", "bbbbb", "a")));
        }

        @Test
        void testEmptyStringHasLengthZero() {
            assertEquals(words("", "a"), ComparatorGymChallenge.oneWordPerLength(words("a", "", "b", "")));
        }

        @Test
        void testDuplicates() {
            assertEquals(words("a", "bb"), ComparatorGymChallenge.oneWordPerLength(words("a", "a", "bb", "bb")));
        }

        @Test
        void testOriginalIsNotModified() {
            List<String> original = words("bb", "a", "cc");
            ComparatorGymChallenge.oneWordPerLength(original);
            assertEquals(words("bb", "a", "cc"), original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<String> input = new ArrayList<>();
            for (int i = 0; i < n; i++) input.add("x".repeat(1 + (i * 7) % 300) + i);
            List<String> result = ComparatorGymChallenge.oneWordPerLength(input);
            for (int i = 1; i < result.size(); i++) assertTrue(result.get(i - 1).length() < result.get(i).length());
            Map<Integer, String> firsts = new HashMap<>();
            for (String w : input) firsts.putIfAbsent(w.length(), w);
            assertEquals(firsts.size(), result.size());
            for (String w : result) assertEquals(w, firsts.get(w.length()));
        }
    }

    // ==========================================================
    // CHALLENGE 13: sortByFrequency
    // ==========================================================
    @Nested
    class SortByFrequencyTests {
        @Test
        void testExamples() {
            assertEquals(words("b", "a", "c"),
                    ComparatorGymChallenge.sortByFrequency(words("b", "a", "b", "c", "a", "b")));
            assertEquals(words("x", "y", "z"), ComparatorGymChallenge.sortByFrequency(words("x", "y", "x", "y", "z")));
        }

        @Test
        void testEmpty() {
            assertEquals(words(), ComparatorGymChallenge.sortByFrequency(words()));
        }

        @Test
        void testSingle() {
            assertEquals(words("a"), ComparatorGymChallenge.sortByFrequency(words("a")));
        }

        @Test
        void testAllSame() {
            assertEquals(words("a"), ComparatorGymChallenge.sortByFrequency(words("a", "a", "a")));
        }

        @Test
        void testMostFrequentFirst() {
            assertEquals(words("c", "b", "a"),
                    ComparatorGymChallenge.sortByFrequency(words("a", "b", "b", "c", "c", "c")));
        }

        @Test
        void testFrequencyBeatsAlphabet() {
            assertEquals(words("z", "a"), ComparatorGymChallenge.sortByFrequency(words("a", "z", "z")));
        }

        @Test
        void testTiesAlphabetical() {
            assertEquals(words("a", "b", "c"), ComparatorGymChallenge.sortByFrequency(words("c", "b", "a")));
            assertEquals(words("a", "b", "c"),
                    ComparatorGymChallenge.sortByFrequency(words("c", "a", "b", "c", "a", "b")));
        }

        @Test
        void testTieIsNormalTextOrder() {
            assertEquals(words("Zed", "apple"), ComparatorGymChallenge.sortByFrequency(words("apple", "Zed")));
        }

        @Test
        void testResultsAreDistinct() {
            List<String> result = ComparatorGymChallenge.sortByFrequency(words("a", "a", "b", "b", "b", "c"));
            assertEquals(3, result.size());
            assertEquals(words("b", "a", "c"), result);
        }

        @Test
        void testCaseSensitive() {
            assertEquals(words("a", "A"), ComparatorGymChallenge.sortByFrequency(words("A", "a", "a")));
        }

        @Test
        void testOriginalIsNotModified() {
            List<String> original = words("b", "a", "b");
            ComparatorGymChallenge.sortByFrequency(original);
            assertEquals(words("b", "a", "b"), original);
        }

        @Test
        void testBigList() {
            int n = 100000;
            List<String> input = new ArrayList<>();
            for (int i = 0; i < n; i++) input.add("w" + String.format("%05d", i % 5000) + (i % 7 == 0 ? "x" : ""));
            List<String> result = ComparatorGymChallenge.sortByFrequency(input);
            Map<String, Integer> counts = new HashMap<>();
            for (String w : input) counts.merge(w, 1, Integer::sum);
            assertEquals(counts.size(), result.size());
            for (int i = 1; i < result.size(); i++) {
                int p = counts.get(result.get(i - 1));
                int q = counts.get(result.get(i));
                assertTrue(p > q || (p == q && result.get(i - 1).compareTo(result.get(i)) < 0));
            }
        }

        @Test
        void testBigListAllDistinct() {
            int n = 100000;
            List<String> input = new ArrayList<>();
            for (int i = n - 1; i >= 0; i--) input.add(String.format("w%06d", i));
            List<String> result = ComparatorGymChallenge.sortByFrequency(input);
            assertEquals(n, result.size());
            for (int i = 0; i < n; i++) assertEquals(String.format("w%06d", i), result.get(i));
        }
    }

    // ==========================================================
    // CHALLENGE 14: rankScores
    // ==========================================================
    @Nested
    class RankScoresTests {
        @Test
        void testExample() {
            assertArrayEquals(new int[]{4, 1, 1, 3}, ComparatorGymChallenge.rankScores(new int[]{50, 80, 80, 60}));
        }

        @Test
        void testEmpty() {
            assertArrayEquals(new int[0], ComparatorGymChallenge.rankScores(new int[0]));
        }

        @Test
        void testSingle() {
            assertArrayEquals(new int[]{1}, ComparatorGymChallenge.rankScores(new int[]{7}));
        }

        @Test
        void testDistinctScores() {
            assertArrayEquals(new int[]{3, 1, 2}, ComparatorGymChallenge.rankScores(new int[]{10, 30, 20}));
        }

        @Test
        void testHighestIsRankOne() {
            assertArrayEquals(new int[]{1, 2, 3}, ComparatorGymChallenge.rankScores(new int[]{9, 5, 1}));
            assertArrayEquals(new int[]{3, 2, 1}, ComparatorGymChallenge.rankScores(new int[]{1, 5, 9}));
        }

        @Test
        void testAllEqual() {
            assertArrayEquals(new int[]{1, 1, 1, 1}, ComparatorGymChallenge.rankScores(new int[]{5, 5, 5, 5}));
        }

        @Test
        void testTiedRanksSkipNumbers() {
            assertArrayEquals(new int[]{1, 1, 3}, ComparatorGymChallenge.rankScores(new int[]{90, 90, 70}));
            assertArrayEquals(new int[]{1, 2, 2, 2, 5}, ComparatorGymChallenge.rankScores(new int[]{9, 5, 5, 5, 1}));
        }

        @Test
        void testTieAtTheBottom() {
            assertArrayEquals(new int[]{1, 2, 2}, ComparatorGymChallenge.rankScores(new int[]{100, 50, 50}));
        }

        @Test
        void testNegativeScores() {
            assertArrayEquals(new int[]{3, 1, 2}, ComparatorGymChallenge.rankScores(new int[]{-10, 5, -1}));
        }

        @Test
        void testExtremeScores() {
            assertArrayEquals(new int[]{3, 1, 2},
                    ComparatorGymChallenge.rankScores(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, 0}));
            assertArrayEquals(new int[]{2, 1}, ComparatorGymChallenge.rankScores(new int[]{-1, Integer.MAX_VALUE}));
        }

        @Test
        void testInputIsNotChanged() {
            int[] scores = {3, 1, 2};
            ComparatorGymChallenge.rankScores(scores);
            assertArrayEquals(new int[]{3, 1, 2}, scores);
        }

        @Test
        void testBigArrayDistinct() {
            int n = 100000;
            int[] scores = new int[n];
            for (int i = 0; i < n; i++) scores[i] = i;
            int[] ranks = ComparatorGymChallenge.rankScores(scores);
            for (int i = 0; i < n; i++) assertEquals(n - i, ranks[i]);
        }

        @Test
        void testBigArrayAllEqual() {
            int n = 100000;
            int[] ranks = ComparatorGymChallenge.rankScores(new int[n]);
            for (int i = 0; i < n; i++) assertEquals(1, ranks[i]);
        }

        @Test
        void testBigArrayWithManyTies() {
            int n = 100000;
            int[] scores = new int[n];
            for (int i = 0; i < n; i++) scores[i] = i % 100;
            int[] ranks = ComparatorGymChallenge.rankScores(scores);
            for (int i = 0; i < n; i += 997) assertEquals(1 + (99 - scores[i]) * 1000, ranks[i]);
        }
    }

    // ==========================================================
    // CHALLENGE 15: lengthThenReverseAlphabetical
    // ==========================================================
    @Nested
    class LengthThenReverseAlphabeticalTests {
        private final Comparator<String> order = ComparatorGymChallenge.lengthThenReverseAlphabetical();

        @Test
        void testExample() {
            List<String> list = words("bb", "a", "c", "ab", "zz");
            list.sort(order);
            assertEquals(words("c", "a", "zz", "bb", "ab"), list);
        }

        @Test
        void testShorterFirst() {
            assertTrue(order.compare("z", "aa") < 0);
            assertTrue(order.compare("aa", "z") > 0);
        }

        @Test
        void testSameLengthReverseAlphabetical() {
            assertTrue(order.compare("b", "a") < 0);
            assertTrue(order.compare("a", "b") > 0);
            assertTrue(order.compare("zz", "za") < 0);
        }

        @Test
        void testEqualStringsCompareAsZero() {
            assertEquals(0, order.compare("same", "same"));
            assertEquals(0, order.compare("", ""));
        }

        @Test
        void testOnlyEqualStringsCompareAsZero() {
            assertTrue(order.compare("ab", "ba") != 0);
            assertTrue(order.compare("a", "A") != 0);
        }

        @Test
        void testEmptyStringIsTheShortest() {
            assertTrue(order.compare("", "a") < 0);
        }

        @Test
        void testSortingAList() {
            List<String> list = words("pear", "fig", "kiwi", "apple", "plum", "date", "ox");
            list.sort(order);
            assertEquals(words("ox", "fig", "plum", "pear", "kiwi", "date", "apple"), list);
        }

        @Test
        void testNormalTextOrderForCase() {
            // 'a' (97) is bigger than 'Z' (90), so in reverse order "a" comes first
            assertTrue(order.compare("a", "Z") < 0);
            assertTrue(order.compare("Z", "a") > 0);
        }

        @Test
        void testIsAntisymmetric() {
            String[] samples = {"", "a", "b", "ab", "ba", "abc", "Zed", "zed"};
            for (String x : samples) {
                for (String y : samples) {
                    assertEquals(Integer.signum(order.compare(x, y)), -Integer.signum(order.compare(y, x)));
                }
            }
        }

        @Test
        void testIsTransitive() {
            String[] samples = {"", "a", "b", "ab", "ba", "abc", "cba"};
            for (String x : samples) {
                for (String y : samples) {
                    for (String z : samples) {
                        if (order.compare(x, y) <= 0 && order.compare(y, z) <= 0) {
                            assertTrue(order.compare(x, z) <= 0);
                        }
                    }
                }
            }
        }

        @Test
        void testKeepsDifferentStringsInATreeSet() {
            java.util.TreeSet<String> set = new java.util.TreeSet<>(order);
            set.addAll(words("ab", "ba", "cd", "dc", "a", "b"));
            assertEquals(6, set.size());
        }

        @Test
        void testEachCallGivesAWorkingComparator() {
            Comparator<String> first = ComparatorGymChallenge.lengthThenReverseAlphabetical();
            Comparator<String> second = ComparatorGymChallenge.lengthThenReverseAlphabetical();
            assertTrue(first.compare("a", "bb") < 0);
            assertTrue(second.compare("b", "a") < 0);
        }

        @Test
        void testBigSort() {
            int n = 100000;
            List<String> list = new ArrayList<>();
            for (int i = 0; i < n; i++) list.add(Integer.toString(i * 7919 % n));
            list.sort(order);
            for (int i = 1; i < n; i++) {
                String p = list.get(i - 1);
                String q = list.get(i);
                assertTrue(p.length() < q.length() || (p.length() == q.length() && p.compareTo(q) >= 0));
            }
        }
    }
}