package dev.perfectbogus.characters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import java.math.BigInteger;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class ShiftDrillsChallengeTest {

    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    private static String randomText(String alphabet, int length, long seed) {
        Random random = new Random(seed);
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) sb.append(alphabet.charAt(random.nextInt(alphabet.length())));
        return sb.toString();
    }

    // ==========================================================
    // CHALLENGE 1: caesar
    // ==========================================================
    @Nested
    class CaesarTests {
        @Test
        void testExample() {
            assertEquals("Khoor, Zruog!", ShiftDrillsChallenge.caesar("Hello, World!", 3));
        }

        @Test
        void testNegativeExample() {
            assertEquals("zab", ShiftDrillsChallenge.caesar("abc", -1));
        }

        @Test
        void testEmpty() {
            assertEquals("", ShiftDrillsChallenge.caesar("", 5));
        }

        @Test
        void testZeroShift() {
            assertEquals("Hello, World 123", ShiftDrillsChallenge.caesar("Hello, World 123", 0));
        }

        @Test
        void testWrapLower() {
            assertEquals("abc", ShiftDrillsChallenge.caesar("xyz", 3));
            assertEquals("a", ShiftDrillsChallenge.caesar("z", 1));
        }

        @Test
        void testWrapUpper() {
            assertEquals("ABC", ShiftDrillsChallenge.caesar("XYZ", 3));
            assertEquals("A", ShiftDrillsChallenge.caesar("Z", 1));
        }

        @Test
        void testNegativeWrap() {
            assertEquals("xyz", ShiftDrillsChallenge.caesar("abc", -3));
            assertEquals("Z", ShiftDrillsChallenge.caesar("A", -1));
        }

        @Test
        void testFullTurnsDoNothing() {
            assertEquals("Hello", ShiftDrillsChallenge.caesar("Hello", 26));
            assertEquals("Hello", ShiftDrillsChallenge.caesar("Hello", -52));
            assertEquals("Hello", ShiftDrillsChallenge.caesar("Hello", 2600));
        }

        @Test
        void testBigShifts() {
            assertEquals("Ifmmp", ShiftDrillsChallenge.caesar("Hello", 27));
            assertEquals("Gdkkn", ShiftDrillsChallenge.caesar("Hello", -27));
            assertEquals("Hello", ShiftDrillsChallenge.caesar("Hello", 26 * 1000));
        }

        @Test
        void testExtremeShifts() {
            // 2147483647 = 26 * 82595524 + 23
            assertEquals("x", ShiftDrillsChallenge.caesar("a", Integer.MAX_VALUE));
            // -2147483648 = -26 * 82595525 + 2
            assertEquals("c", ShiftDrillsChallenge.caesar("a", Integer.MIN_VALUE));
            assertEquals("W", ShiftDrillsChallenge.caesar("Z", Integer.MAX_VALUE));
        }

        @Test
        void testOtherCharactersStay() {
            assertEquals("1 2-3_é!?\n\t", ShiftDrillsChallenge.caesar("1 2-3_é!?\n\t", 7));
        }

        @Test
        void testCaseIsKept() {
            assertEquals("bCdE", ShiftDrillsChallenge.caesar("aBcD", 1));
        }

        @Test
        void testCharactersNextToTheLetterRanges() {
            // '@' is just before 'A', '[' just after 'Z', '`' before 'a', '{' after 'z'
            assertEquals("@[`{", ShiftDrillsChallenge.caesar("@[`{", 1));
            assertEquals("A@", ShiftDrillsChallenge.caesar("A@", 0));
        }

        @Test
        void testEveryShiftRoundTrip() {
            String text = "The Quick Brown Fox, 42 times!";
            for (int shift = -60; shift <= 60; shift++) {
                assertEquals(text, ShiftDrillsChallenge.caesar(ShiftDrillsChallenge.caesar(text, shift), -shift));
            }
        }

        @Test
        void testBigText() {
            String text = randomText(LOWER + UPPER + " .,", 1_000_000, 1);
            String shifted = ShiftDrillsChallenge.caesar(text, 5);
            assertEquals(text.length(), shifted.length());
            assertEquals(text, ShiftDrillsChallenge.caesar(shifted, -5));
            String one = String.valueOf(text.charAt(777));
            assertEquals(shifted.charAt(777), ShiftDrillsChallenge.caesar(one, 5).charAt(0));
        }
    }

    // ==========================================================
    // CHALLENGE 2: shiftDigits
    // ==========================================================
    @Nested
    class ShiftDigitsTests {
        @Test
        void testExample() {
            assertEquals("4523", ShiftDrillsChallenge.shiftDigits("1290", 3));
            assertEquals("908", ShiftDrillsChallenge.shiftDigits("019", -1));
        }

        @Test
        void testEmpty() {
            assertEquals("", ShiftDrillsChallenge.shiftDigits("", 4));
        }

        @Test
        void testZero() {
            assertEquals("0123456789", ShiftDrillsChallenge.shiftDigits("0123456789", 0));
        }

        @Test
        void testWrapAfterNine() {
            assertEquals("0", ShiftDrillsChallenge.shiftDigits("9", 1));
            assertEquals("1", ShiftDrillsChallenge.shiftDigits("9", 2));
            assertEquals("9", ShiftDrillsChallenge.shiftDigits("9", 10));
        }

        @Test
        void testNegativeWrap() {
            assertEquals("9", ShiftDrillsChallenge.shiftDigits("0", -1));
            assertEquals("8", ShiftDrillsChallenge.shiftDigits("0", -2));
            assertEquals("5", ShiftDrillsChallenge.shiftDigits("5", -10));
        }

        @Test
        void testAllDigitsByOne() {
            assertEquals("1234567890", ShiftDrillsChallenge.shiftDigits("0123456789", 1));
            assertEquals("9012345678", ShiftDrillsChallenge.shiftDigits("0123456789", -1));
        }

        @Test
        void testBigShift() {
            assertEquals("3", ShiftDrillsChallenge.shiftDigits("0", 123));
            assertEquals("7", ShiftDrillsChallenge.shiftDigits("0", -123));
        }

        @Test
        void testExtremeShifts() {
            // 2147483647 mod 10 = 7, -2147483648 mod 10 = 2 (mathematical)
            assertEquals("7", ShiftDrillsChallenge.shiftDigits("0", Integer.MAX_VALUE));
            assertEquals("2", ShiftDrillsChallenge.shiftDigits("0", Integer.MIN_VALUE));
            assertEquals("6", ShiftDrillsChallenge.shiftDigits("9", Integer.MAX_VALUE));
        }

        @Test
        void testRepeatedDigitsAndLeadingZeros() {
            assertEquals("5555", ShiftDrillsChallenge.shiftDigits("0000", 5));
            assertEquals("002", ShiftDrillsChallenge.shiftDigits("991", 1));
        }

        @Test
        void testRoundTrip() {
            String text = randomText("0123456789", 5000, 2);
            for (int n = -25; n <= 25; n++) {
                assertEquals(text, ShiftDrillsChallenge.shiftDigits(ShiftDrillsChallenge.shiftDigits(text, n), -n));
            }
        }

        @Test
        void testBigText() {
            String text = randomText("0123456789", 1_000_000, 3);
            String shifted = ShiftDrillsChallenge.shiftDigits(text, 7);
            assertEquals(1_000_000, shifted.length());
            for (int i = 0; i < 1000; i++) {
                int k = i * 997;
                assertEquals((text.charAt(k) - '0' + 7) % 10, shifted.charAt(k) - '0');
            }
        }
    }

    // ==========================================================
    // CHALLENGE 3: alphabetPositions
    // ==========================================================
    @Nested
    class AlphabetPositionsTests {
        @Test
        void testExamples() {
            assertEquals("8 5 12 12 15", ShiftDrillsChallenge.alphabetPositions("Hello"));
            assertEquals("1 26", ShiftDrillsChallenge.alphabetPositions("a-Z!"));
        }

        @Test
        void testEmpty() {
            assertEquals("", ShiftDrillsChallenge.alphabetPositions(""));
        }

        @Test
        void testNoLetters() {
            assertEquals("", ShiftDrillsChallenge.alphabetPositions("123 !?-"));
        }

        @Test
        void testSingleLetter() {
            assertEquals("1", ShiftDrillsChallenge.alphabetPositions("a"));
            assertEquals("26", ShiftDrillsChallenge.alphabetPositions("Z"));
        }

        @Test
        void testWholeAlphabet() {
            StringBuilder expected = new StringBuilder();
            for (int i = 1; i <= 26; i++) expected.append(i == 1 ? "" : " ").append(i);
            assertEquals(expected.toString(), ShiftDrillsChallenge.alphabetPositions(LOWER));
            assertEquals(expected.toString(), ShiftDrillsChallenge.alphabetPositions(UPPER));
        }

        @Test
        void testUpperAndLowerGiveTheSame() {
            assertEquals(ShiftDrillsChallenge.alphabetPositions("hello world"),
                    ShiftDrillsChallenge.alphabetPositions("HeLLo WoRLD"));
        }

        @Test
        void testNoSpaceAtTheStartOrEnd() {
            assertEquals("3 1 20", ShiftDrillsChallenge.alphabetPositions("  1 cat 2  "));
        }

        @Test
        void testSeparatorsAreIgnored() {
            assertEquals("1 2 3", ShiftDrillsChallenge.alphabetPositions("a,b;c"));
            assertEquals("1 1", ShiftDrillsChallenge.alphabetPositions("a1a"));
        }

        @Test
        void testNeighboursOfTheRanges() {
            assertEquals("", ShiftDrillsChallenge.alphabetPositions("@[`{"));
            assertEquals("1 26 1 26", ShiftDrillsChallenge.alphabetPositions("@A[Z`a{z"));
        }

        @Test
        void testNonAsciiLettersAreIgnored() {
            assertEquals("1 2", ShiftDrillsChallenge.alphabetPositions("aéñb"));
        }

        @Test
        void testRepeated() {
            assertEquals("1 1 1", ShiftDrillsChallenge.alphabetPositions("aAa"));
        }

        @Test
        void testBigText() {
            String text = randomText(LOWER, 300_000, 4);
            String result = ShiftDrillsChallenge.alphabetPositions(text);
            String[] parts = result.split(" ");
            assertEquals(300_000, parts.length);
            for (int i = 0; i < 300_000; i += 1234) assertEquals(text.charAt(i) - 'a' + 1, Integer.parseInt(parts[i]));
        }
    }

    // ==========================================================
    // CHALLENGE 4: fromPositions
    // ==========================================================
    @Nested
    class FromPositionsTests {
        @Test
        void testExample() {
            assertEquals("hello", ShiftDrillsChallenge.fromPositions("8 5 12 12 15"));
        }

        @Test
        void testEmpty() {
            assertEquals("", ShiftDrillsChallenge.fromPositions(""));
        }

        @Test
        void testSingle() {
            assertEquals("a", ShiftDrillsChallenge.fromPositions("1"));
            assertEquals("z", ShiftDrillsChallenge.fromPositions("26"));
            assertEquals("j", ShiftDrillsChallenge.fromPositions("10"));
        }

        @Test
        void testWholeAlphabet() {
            StringBuilder codes = new StringBuilder();
            for (int i = 1; i <= 26; i++) codes.append(i == 1 ? "" : " ").append(i);
            assertEquals(LOWER, ShiftDrillsChallenge.fromPositions(codes.toString()));
        }

        @Test
        void testOneAndTwoDigitNumbers() {
            assertEquals("aja", ShiftDrillsChallenge.fromPositions("1 10 1"));
            assertEquals("tsr", ShiftDrillsChallenge.fromPositions("20 19 18"));
        }

        @Test
        void testRepeats() {
            assertEquals("aaa", ShiftDrillsChallenge.fromPositions("1 1 1"));
        }

        @Test
        void testIsTheOppositeOfAlphabetPositions() {
            String text = randomText(LOWER, 2000, 5);
            assertEquals(text, ShiftDrillsChallenge.fromPositions(ShiftDrillsChallenge.alphabetPositions(text)));
        }

        @Test
        void testResultIsLowercase() {
            assertEquals("abc", ShiftDrillsChallenge.fromPositions("1 2 3"));
        }

        @Test
        void testBoundaries() {
            assertEquals("yz", ShiftDrillsChallenge.fromPositions("25 26"));
            assertEquals("ab", ShiftDrillsChallenge.fromPositions("1 2"));
        }

        @Test
        void testBigText() {
            String text = randomText(LOWER, 300_000, 6);
            assertEquals(text, ShiftDrillsChallenge.fromPositions(ShiftDrillsChallenge.alphabetPositions(text)));
        }
    }

    // ==========================================================
    // CHALLENGE 5: incrementNumber
    // ==========================================================
    @Nested
    class IncrementNumberTests {
        @Test
        void testExamples() {
            assertEquals("1300", ShiftDrillsChallenge.incrementNumber("1299"));
            assertEquals("1000", ShiftDrillsChallenge.incrementNumber("999"));
            assertEquals("1", ShiftDrillsChallenge.incrementNumber("0"));
        }

        @Test
        void testNoCarry() {
            assertEquals("124", ShiftDrillsChallenge.incrementNumber("123"));
            assertEquals("2", ShiftDrillsChallenge.incrementNumber("1"));
        }

        @Test
        void testExamplesExtended() {
            assertEquals("1300", ShiftDrillsChallenge.incrementNumberExtended("1299"));
            assertEquals("1000", ShiftDrillsChallenge.incrementNumberExtended("999"));
            assertEquals("1", ShiftDrillsChallenge.incrementNumberExtended("0"));
        }

        @Test
        void testNoCarryExtended() {
            assertEquals("124", ShiftDrillsChallenge.incrementNumberExtended("123"));
            assertEquals("2", ShiftDrillsChallenge.incrementNumberExtended("1"));
        }

        @Test
        void testSingleDigits() {
            for (int d = 0; d < 9; d++) {
                assertEquals(String.valueOf(d + 1), ShiftDrillsChallenge.incrementNumber(String.valueOf(d)));
            }
            assertEquals("10", ShiftDrillsChallenge.incrementNumber("9"));
        }

        @Test
        void testCarryOnce() {
            assertEquals("130", ShiftDrillsChallenge.incrementNumber("129"));
            assertEquals("20", ShiftDrillsChallenge.incrementNumber("19"));
        }

        @Test
        void testCarryInTheMiddle() {
            assertEquals("1000000001", ShiftDrillsChallenge.incrementNumber("1000000000"));
            assertEquals("5100", ShiftDrillsChallenge.incrementNumber("5099"));
            assertEquals("90", ShiftDrillsChallenge.incrementNumber("89"));
        }

        @Test
        void testAllNines() {
            assertEquals("10", ShiftDrillsChallenge.incrementNumber("9"));
            assertEquals("100", ShiftDrillsChallenge.incrementNumber("99"));
            assertEquals("10000", ShiftDrillsChallenge.incrementNumber("9999"));
        }

        @Test
        void testTrailingZeros() {
            assertEquals("101", ShiftDrillsChallenge.incrementNumber("100"));
            assertEquals("1001", ShiftDrillsChallenge.incrementNumber("1000"));
        }

        @Test
        void testNinesAtTheStartOnlyDoNotCarryForever() {
            assertEquals("9901", ShiftDrillsChallenge.incrementNumber("9900"));
            assertEquals("9910", ShiftDrillsChallenge.incrementNumber("9909"));
        }

        @Test
        void testBiggerThanLong() {
            assertEquals("9223372036854775808", ShiftDrillsChallenge.incrementNumber("9223372036854775807"));
            assertEquals("100000000000000000000", ShiftDrillsChallenge.incrementNumber("99999999999999999999"));
            assertEquals("12345678901234567890123457",
                    ShiftDrillsChallenge.incrementNumber("12345678901234567890123456"));
        }

        @Test
        void testHugeAllNines() {
            int n = 100_000;
            String nines = "9".repeat(n);
            String expected = "1" + "0".repeat(n);
            assertEquals(expected, ShiftDrillsChallenge.incrementNumber(nines));
        }

        @Test
        void testHugeNumbers() {
            String number = randomText("0123456789", 100_000, 7).replaceFirst("^0+", "1");
            String expected = new BigInteger(number).add(BigInteger.ONE).toString();
            assertEquals(expected, ShiftDrillsChallenge.incrementNumber(number));
        }

        @Test
        void testHugeWithLongCarryChain() {
            String number = "1" + "9".repeat(99_999);
            assertEquals("2" + "0".repeat(99_999), ShiftDrillsChallenge.incrementNumber(number));
        }
    }

    // ==========================================================
    // CHALLENGE 6: addNumbers
    // ==========================================================
    @Nested
    class AddNumbersTests {
        @Test
        void testExamples() {
            assertEquals("1000", ShiftDrillsChallenge.addNumbers("999", "1"));
            assertEquals("65", ShiftDrillsChallenge.addNumbers("58", "7"));
            assertEquals("0", ShiftDrillsChallenge.addNumbers("0", "0"));
        }

        @Test
        void testZeroPlusNumber() {
            assertEquals("12345", ShiftDrillsChallenge.addNumbers("0", "12345"));
            assertEquals("12345", ShiftDrillsChallenge.addNumbers("12345", "0"));
        }

        @Test
        void testSameLengthNoCarry() {
            assertEquals("579", ShiftDrillsChallenge.addNumbers("123", "456"));
        }

        @Test
        void testSameLengthWithCarry() {
            assertEquals("1000", ShiftDrillsChallenge.addNumbers("555", "445"));
            assertEquals("18", ShiftDrillsChallenge.addNumbers("9", "9"));
        }

        @Test
        void testFirstIsLonger() {
            assertEquals("1003", ShiftDrillsChallenge.addNumbers("1000", "3"));
            assertEquals("10000", ShiftDrillsChallenge.addNumbers("9999", "1"));
        }

        @Test
        void testSecondIsLonger() {
            assertEquals("1003", ShiftDrillsChallenge.addNumbers("3", "1000"));
            assertEquals("10000", ShiftDrillsChallenge.addNumbers("1", "9999"));
        }

        @Test
        void testCarryTravelsThroughTheLongNumber() {
            assertEquals("100000", ShiftDrillsChallenge.addNumbers("99999", "1"));
            assertEquals("100000", ShiftDrillsChallenge.addNumbers("1", "99999"));
            assertEquals("1090", ShiftDrillsChallenge.addNumbers("999", "91"));
        }

        @Test
        void testFinalCarryAddsADigit() {
            assertEquals("1998", ShiftDrillsChallenge.addNumbers("999", "999"));
            assertEquals("100", ShiftDrillsChallenge.addNumbers("50", "50"));
        }

        @Test
        void testNoLeadingZeros() {
            assertEquals("1", ShiftDrillsChallenge.addNumbers("0", "1"));
            assertEquals("10", ShiftDrillsChallenge.addNumbers("5", "5"));
        }

        @Test
        void testBiggerThanLong() {
            assertEquals("18446744073709551614",
                    ShiftDrillsChallenge.addNumbers("9223372036854775807", "9223372036854775807"));
            assertEquals("100000000000000000000", ShiftDrillsChallenge.addNumbers("99999999999999999999", "1"));
        }

        @Test
        void testIsCommutative() {
            assertEquals(ShiftDrillsChallenge.addNumbers("98765", "4321"),
                    ShiftDrillsChallenge.addNumbers("4321", "98765"));
            assertEquals("103086", ShiftDrillsChallenge.addNumbers("98765", "4321"));
        }

        @Test
        void testHugeNumbers() {
            String a = "9" + randomText("0123456789", 99_999, 8);
            String b = "1" + randomText("0123456789", 99_990, 9);
            String expected = new BigInteger(a).add(new BigInteger(b)).toString();
            assertEquals(expected, ShiftDrillsChallenge.addNumbers(a, b));
            assertEquals(expected, ShiftDrillsChallenge.addNumbers(b, a));
        }

        @Test
        void testHugeAllNines() {
            int n = 100_000;
            assertEquals("1" + "0".repeat(n), ShiftDrillsChallenge.addNumbers("9".repeat(n), "1"));
            assertEquals("1" + "9".repeat(n - 1) + "8", ShiftDrillsChallenge.addNumbers("9".repeat(n), "9".repeat(n)));
        }
    }

    // ==========================================================
    // CHALLENGE 7: stepsBetween
    // ==========================================================
    @Nested
    class StepsBetweenTests {
        @Test
        void testExamples() {
            assertEquals(3, ShiftDrillsChallenge.stepsBetween('a', 'd'));
            assertEquals(4, ShiftDrillsChallenge.stepsBetween('x', 'b'));
            assertEquals(23, ShiftDrillsChallenge.stepsBetween('d', 'a'));
            assertEquals(0, ShiftDrillsChallenge.stepsBetween('c', 'c'));
        }

        @Test
        void testNextLetter() {
            assertEquals(1, ShiftDrillsChallenge.stepsBetween('a', 'b'));
            assertEquals(1, ShiftDrillsChallenge.stepsBetween('y', 'z'));
        }

        @Test
        void testWrapFromZ() {
            assertEquals(1, ShiftDrillsChallenge.stepsBetween('z', 'a'));
            assertEquals(2, ShiftDrillsChallenge.stepsBetween('z', 'b'));
            assertEquals(25, ShiftDrillsChallenge.stepsBetween('z', 'y'));
        }

        @Test
        void testExtremes() {
            assertEquals(25, ShiftDrillsChallenge.stepsBetween('a', 'z'));
            assertEquals(25, ShiftDrillsChallenge.stepsBetween('b', 'a'));
        }

        @Test
        void testSameLetterIsZero() {
            for (char c = 'a'; c <= 'z'; c++) assertEquals(0, ShiftDrillsChallenge.stepsBetween(c, c));
        }

        @Test
        void testEveryPair() {
            for (int i = 0; i < 26; i++) {
                for (int j = 0; j < 26; j++) {
                    int expected = j >= i ? j - i : j - i + 26;
                    assertEquals(expected, ShiftDrillsChallenge.stepsBetween((char) ('a' + i), (char) ('a' + j)));
                }
            }
        }

        @Test
        void testStepsThereAndBackAddUpTo26() {
            for (char a = 'a'; a <= 'z'; a++) {
                for (char b = 'a'; b <= 'z'; b++) {
                    if (a != b) {
                        int there = ShiftDrillsChallenge.stepsBetween(a, b);
                        assertEquals(26, there + ShiftDrillsChallenge.stepsBetween(b, a));
                    }
                }
            }
        }

        @Test
        void testWalkingTheStepsGetsThere() {
            char from = 'q';
            char to = 'e';
            int steps = ShiftDrillsChallenge.stepsBetween(from, to);
            assertEquals(to, ShiftDrillsChallenge.caesar(String.valueOf(from), steps).charAt(0));
        }
    }

    // ==========================================================
    // CHALLENGE 8: letterCounts
    // ==========================================================
    @Nested
    class LetterCountsTests {
        private int[] counts(String letters) {
            int[] result = new int[26];
            for (char c : letters.toCharArray()) result[c - 'a']++;
            return result;
        }

        @Test
        void testExample() {
            int[] result = ShiftDrillsChallenge.letterCounts("banana");
            assertEquals(26, result.length);
            assertEquals(3, result[0]);
            assertEquals(1, result[1]);
            assertEquals(2, result[13]);
            assertEquals(6, java.util.Arrays.stream(result).sum());
        }

        @Test
        void testEmpty() {
            assertArrayEquals(new int[26], ShiftDrillsChallenge.letterCounts(""));
        }

        @Test
        void testAlwaysLength26() {
            assertEquals(26, ShiftDrillsChallenge.letterCounts("abc").length);
            assertEquals(26, ShiftDrillsChallenge.letterCounts("").length);
        }

        @Test
        void testOnlyFirstAndLastLetter() {
            int[] result = ShiftDrillsChallenge.letterCounts("azzaz");
            assertEquals(2, result[0]);
            assertEquals(3, result[25]);
            assertEquals(5, java.util.Arrays.stream(result).sum());
        }

        @Test
        void testWholeAlphabet() {
            int[] expected = new int[26];
            java.util.Arrays.fill(expected, 1);
            assertArrayEquals(expected, ShiftDrillsChallenge.letterCounts(LOWER));
        }

        @Test
        void testUppercaseIsIgnored() {
            assertArrayEquals(counts("a"), ShiftDrillsChallenge.letterCounts("aAB"));
            assertArrayEquals(new int[26], ShiftDrillsChallenge.letterCounts(UPPER));
        }

        @Test
        void testOtherCharactersAreIgnored() {
            assertArrayEquals(counts("ab"), ShiftDrillsChallenge.letterCounts("a 1-b!é"));
            assertArrayEquals(new int[26], ShiftDrillsChallenge.letterCounts("123 !?"));
        }

        @Test
        void testNeighboursOfTheRange() {
            assertArrayEquals(new int[26], ShiftDrillsChallenge.letterCounts("`{@["));
            assertArrayEquals(counts("az"), ShiftDrillsChallenge.letterCounts("`a{z"));
        }

        @Test
        void testEachCallGivesANewArray() {
            int[] first = ShiftDrillsChallenge.letterCounts("aaa");
            first[0] = 99;
            assertEquals(3, ShiftDrillsChallenge.letterCounts("aaa")[0]);
        }

        @Test
        void testBigText() {
            String text = randomText(LOWER, 1_000_000, 10);
            int[] result = ShiftDrillsChallenge.letterCounts(text);
            int total = 0;
            for (int v : result) total += v;
            assertEquals(1_000_000, total);
            int a = 0;
            for (int i = 0; i < text.length(); i++) if (text.charAt(i) == 'a') a++;
            assertEquals(a, result[0]);
        }
    }

    // ==========================================================
    // CHALLENGE 9: sortLetters
    // ==========================================================
    @Nested
    class SortLettersTests {
        @Test
        void testExample() {
            assertEquals("aaabnn", ShiftDrillsChallenge.sortLetters("banana"));
        }

        @Test
        void testEmpty() {
            assertEquals("", ShiftDrillsChallenge.sortLetters(""));
        }

        @Test
        void testExampleExtended() {
            assertEquals("aaabnn", ShiftDrillsChallenge.sortLettersExtended("banana"));
        }

        @Test
        void testEmptyExtended() {
            assertEquals("", ShiftDrillsChallenge.sortLettersExtended(""));
        }

        @Test
        void testSingle() {
            assertEquals("q", ShiftDrillsChallenge.sortLetters("q"));
        }

        @Test
        void testAlreadySorted() {
            assertEquals("abcxyz", ShiftDrillsChallenge.sortLetters("abcxyz"));
        }

        @Test
        void testReverse() {
            assertEquals(LOWER, ShiftDrillsChallenge.sortLetters(new StringBuilder(LOWER).reverse().toString()));
        }

        @Test
        void testAllSame() {
            assertEquals("zzzz", ShiftDrillsChallenge.sortLetters("zzzz"));
        }

        @Test
        void testDuplicatesAreKept() {
            assertEquals("aabbcc", ShiftDrillsChallenge.sortLetters("cbacba"));
            assertEquals("aazz", ShiftDrillsChallenge.sortLetters("zaza"));
        }

        @Test
        void testSameLength() {
            String text = "thequickbrownfoxjumpsoverthelazydog";
            String result = ShiftDrillsChallenge.sortLetters(text);
            assertEquals(text.length(), result.length());
            assertEquals("abcdeeefghhijklmnoooopqrrsttuuvwxyz", result);
        }

        @Test
        void testBigText() {
            String text = randomText(LOWER, 1_000_000, 11);
            String result = ShiftDrillsChallenge.sortLetters(text);
            assertEquals(1_000_000, result.length());
            for (int i = 1; i < result.length(); i++) assertTrue(result.charAt(i - 1) <= result.charAt(i));
            int[] before = ShiftDrillsChallenge.letterCounts(text);
            int[] after = ShiftDrillsChallenge.letterCounts(result);
            assertArrayEquals(before, after);
        }

        @Test
        void testBigTextOfOneLetter() {
            String text = "m".repeat(1_000_000);
            assertEquals(text, ShiftDrillsChallenge.sortLetters(text));
        }
    }

    // ==========================================================
    // CHALLENGE 10: isPangram
    // ==========================================================
    @Nested
    class IsPangramTests {
        @Test
        void testExamples() {
            assertTrue(ShiftDrillsChallenge.isPangram("The quick brown fox jumps over the lazy dog"));
            assertFalse(ShiftDrillsChallenge.isPangram("Hello world"));
        }

        @Test
        void testEmpty() {
            assertFalse(ShiftDrillsChallenge.isPangram(""));
        }

        @Test
        void testAlphabet() {
            assertTrue(ShiftDrillsChallenge.isPangram(LOWER));
            assertTrue(ShiftDrillsChallenge.isPangram(UPPER));
        }

        @Test
        void testMixedCase() {
            assertTrue(ShiftDrillsChallenge.isPangram("AbCdEfGhIjKlMnOpQrStUvWxYz"));
            assertTrue(ShiftDrillsChallenge.isPangram("abcdefghijklm" + "NOPQRSTUVWXYZ"));
        }

        @Test
        void testMissingOneLetter() {
            for (int i = 0; i < 26; i++) {
                String without = LOWER.substring(0, i) + LOWER.substring(i + 1);
                assertFalse(ShiftDrillsChallenge.isPangram(without));
                assertFalse(ShiftDrillsChallenge.isPangram(without.toUpperCase()));
            }
        }

        @Test
        void testMissingFirstAndLast() {
            assertFalse(ShiftDrillsChallenge.isPangram("bcdefghijklmnopqrstuvwxyz"));
            assertFalse(ShiftDrillsChallenge.isPangram("abcdefghijklmnopqrstuvwxy"));
        }

        @Test
        void testRepeatsDoNotCount() {
            assertFalse(ShiftDrillsChallenge.isPangram("a".repeat(26)));
            assertFalse(ShiftDrillsChallenge.isPangram("abcabcabcabcabcabcabcabcabc"));
        }

        @Test
        void testOtherCharactersAreIgnored() {
            assertTrue(ShiftDrillsChallenge.isPangram("1 a-b!c d,e f.g h?i j;k l:m n(o)p q/r s_t u+v w=x y*z 99"));
            assertFalse(ShiftDrillsChallenge.isPangram("0123456789 !@#$%^&*()"));
        }

        @Test
        void testNeighboursOfTheRangesDoNotCount() {
            // '`' and '{' are next to a and z; '@' and '[' next to A and Z
            assertFalse(ShiftDrillsChallenge.isPangram("`bcdefghijklmnopqrstuvwxy{"));
            assertFalse(ShiftDrillsChallenge.isPangram("@BCDEFGHIJKLMNOPQRSTUVWXY["));
        }

        @Test
        void testNonAsciiLettersDoNotCount() {
            assertFalse(ShiftDrillsChallenge.isPangram("éabcdefghijklmnopqrstuvwxy"));
            assertTrue(ShiftDrillsChallenge.isPangram("éabcdefghijklmnopqrstuvwxyz"));
        }

        @Test
        void testLetterAtTheEnd() {
            assertTrue(ShiftDrillsChallenge.isPangram("a".repeat(100_000) + "bcdefghijklmnopqrstuvwxyz"));
        }

        @Test
        void testBigTextThatLacksALetter() {
            assertFalse(ShiftDrillsChallenge.isPangram(randomText("abcdefghijklmnopqrstuvwxy", 1_000_000, 12)));
            assertTrue(ShiftDrillsChallenge.isPangram(randomText(LOWER, 1_000_000, 13)));
        }
    }

    // ==========================================================
    // CHALLENGE 11: circularDistance
    // ==========================================================
    @Nested
    class CircularDistanceTests {
        @Test
        void testExamples() {
            assertEquals(0, ShiftDrillsChallenge.circularDistance("abc", "abc"));
            assertEquals(1, ShiftDrillsChallenge.circularDistance("a", "z"));
            assertEquals(2, ShiftDrillsChallenge.circularDistance("az", "za"));
            assertEquals(9, ShiftDrillsChallenge.circularDistance("abc", "xyz"));
        }

        @Test
        void testEmpty() {
            assertEquals(0, ShiftDrillsChallenge.circularDistance("", ""));
        }

        @Test
        void testNeighbours() {
            assertEquals(1, ShiftDrillsChallenge.circularDistance("b", "c"));
            assertEquals(1, ShiftDrillsChallenge.circularDistance("c", "b"));
            assertEquals(1, ShiftDrillsChallenge.circularDistance("z", "a"));
        }

        @Test
        void testOppositeSideIs13() {
            assertEquals(13, ShiftDrillsChallenge.circularDistance("a", "n"));
            assertEquals(13, ShiftDrillsChallenge.circularDistance("n", "a"));
            assertEquals(13, ShiftDrillsChallenge.circularDistance("m", "z"));
        }

        @Test
        void testShortWayIsDirect() {
            assertEquals(5, ShiftDrillsChallenge.circularDistance("c", "h"));
            assertEquals(12, ShiftDrillsChallenge.circularDistance("a", "m"));
        }

        @Test
        void testShortWayGoesAround() {
            assertEquals(12, ShiftDrillsChallenge.circularDistance("a", "o"));
            assertEquals(3, ShiftDrillsChallenge.circularDistance("a", "x"));
            assertEquals(2, ShiftDrillsChallenge.circularDistance("b", "z"));
        }

        @Test
        void testIsSymmetric() {
            assertEquals(ShiftDrillsChallenge.circularDistance("hello", "world"),
                    ShiftDrillsChallenge.circularDistance("world", "hello"));
        }

        @Test
        void testSumsOverPositions() {
            // h-w 15 -> 11; e-o 10 -> 10; l-r 6 -> 6; l-l 0; o-d 11 -> 11
            assertEquals(38, ShiftDrillsChallenge.circularDistance("hello", "world"));
        }

        @Test
        void testEveryPairAgainstAFormula() {
            for (int i = 0; i < 26; i++) {
                for (int j = 0; j < 26; j++) {
                    int d = Math.abs(i - j);
                    assertEquals(Math.min(d, 26 - d),
                            ShiftDrillsChallenge.circularDistance(String.valueOf((char) ('a' + i)),
                                    String.valueOf((char) ('a' + j))));
                }
            }
        }

        @Test
        void testBigText() {
            String a = "a".repeat(1_000_000);
            String b = "n".repeat(1_000_000);
            assertEquals(13_000_000, ShiftDrillsChallenge.circularDistance(a, b));
        }

        @Test
        void testBigRandomText() {
            String a = randomText(LOWER, 500_000, 14);
            String b = randomText(LOWER, 500_000, 15);
            long expected = 0;
            for (int i = 0; i < a.length(); i++) {
                int d = Math.abs(a.charAt(i) - b.charAt(i));
                expected += Math.min(d, 26 - d);
            }
            assertEquals((int) expected, ShiftDrillsChallenge.circularDistance(a, b));
        }
    }

    // ==========================================================
    // CHALLENGE 12: lettersFrom
    // ==========================================================
    @Nested
    class LettersFromTests {
        @Test
        void testExamples() {
            assertEquals("xyzab", ShiftDrillsChallenge.lettersFrom('x', 5));
            assertEquals("YZAB", ShiftDrillsChallenge.lettersFrom('Y', 4));
            assertEquals("", ShiftDrillsChallenge.lettersFrom('m', 0));
        }

        @Test
        void testOneLetter() {
            assertEquals("q", ShiftDrillsChallenge.lettersFrom('q', 1));
            assertEquals("Q", ShiftDrillsChallenge.lettersFrom('Q', 1));
        }

        @Test
        void testExamplesExtended() {
            assertEquals("xyzab", ShiftDrillsChallenge.lettersFromExtended('x', 5));
            assertEquals("YZAB", ShiftDrillsChallenge.lettersFromExtended('Y', 4));
            assertEquals("", ShiftDrillsChallenge.lettersFromExtended('m', 0));
        }

        @Test
        void testOneLetterExtended() {
            assertEquals("q", ShiftDrillsChallenge.lettersFromExtended('q', 1));
            assertEquals("Q", ShiftDrillsChallenge.lettersFromExtended('Q', 1));
        }

        @Test
        void testNoWrap() {
            assertEquals("abcde", ShiftDrillsChallenge.lettersFrom('a', 5));
            assertEquals("MNOP", ShiftDrillsChallenge.lettersFrom('M', 4));
        }

        @Test
        void testEndsAtZ() {
            assertEquals("xyz", ShiftDrillsChallenge.lettersFrom('x', 3));
            assertEquals("XYZ", ShiftDrillsChallenge.lettersFrom('X', 3));
        }

        @Test
        void testWrapFromZ() {
            assertEquals("za", ShiftDrillsChallenge.lettersFrom('z', 2));
            assertEquals("ZA", ShiftDrillsChallenge.lettersFrom('Z', 2));
            assertEquals("zabc", ShiftDrillsChallenge.lettersFrom('z', 4));
        }

        @Test
        void testFullAlphabet() {
            assertEquals(LOWER, ShiftDrillsChallenge.lettersFrom('a', 26));
            assertEquals(UPPER, ShiftDrillsChallenge.lettersFrom('A', 26));
            assertEquals("nopqrstuvwxyzabcdefghijklm", ShiftDrillsChallenge.lettersFrom('n', 26));
        }

        @Test
        void testMoreThanOneTurn() {
            assertEquals(LOWER + "abc", ShiftDrillsChallenge.lettersFrom('a', 29));
            assertEquals("yzabc", ShiftDrillsChallenge.lettersFrom('y', 5));
            assertEquals(LOWER + LOWER, ShiftDrillsChallenge.lettersFrom('a', 52));
        }

        @Test
        void testCaseIsKeptAfterWrap() {
            assertEquals("YZABC", ShiftDrillsChallenge.lettersFrom('Y', 5));
            assertEquals("zabc", ShiftDrillsChallenge.lettersFrom('z', 4));
        }

        @Test
        void testLengthIsCount() {
            for (int count = 0; count < 100; count++) {
                assertEquals(count, ShiftDrillsChallenge.lettersFrom('k', count).length());
            }
        }

        @Test
        void testBigCount() {
            String result = ShiftDrillsChallenge.lettersFrom('t', 1_000_000);
            assertEquals(1_000_000, result.length());
            for (int i = 0; i < result.length(); i += 997) {
                assertEquals((char) ('a' + (('t' - 'a') + i) % 26), result.charAt(i));
            }
            assertEquals('t', result.charAt(0));
        }

        @Test
        void testBigCountUpperCase() {
            String result = ShiftDrillsChallenge.lettersFrom('Q', 1_000_000);
            assertEquals(1_000_000, result.length());
            for (int i = 0; i < result.length(); i += 991) {
                assertEquals((char) ('A' + (('Q' - 'A') + i) % 26), result.charAt(i));
            }
        }
    }

    // ==========================================================
    // CHALLENGE 13: shiftWordsByLength
    // ==========================================================
    @Nested
    class ShiftWordsByLengthTests {
        @Test
        void testExamples() {
            assertEquals("def fg", ShiftDrillsChallenge.shiftWordsByLength("abc de"));
            assertEquals("abc", ShiftDrillsChallenge.shiftWordsByLength("xyz"));
            assertEquals("b c", ShiftDrillsChallenge.shiftWordsByLength("a b"));
        }

        @Test
        void testEmpty() {
            assertEquals("", ShiftDrillsChallenge.shiftWordsByLength(""));
        }

        @Test
        void testSingleLetter() {
            assertEquals("b", ShiftDrillsChallenge.shiftWordsByLength("a"));
            assertEquals("a", ShiftDrillsChallenge.shiftWordsByLength("z"));
        }

        @Test
        void testEachWordUsesItsOwnLength() {
            // hi (2) -> jk, there (5) -> ymjwj
            assertEquals("jk ymjwj", ShiftDrillsChallenge.shiftWordsByLength("hi there"));
        }

        @Test
        void testWrapAround() {
            assertEquals("ab", ShiftDrillsChallenge.shiftWordsByLength("yz"));
            assertEquals("cba", ShiftDrillsChallenge.shiftWordsByLength("zyx"));
        }

        @Test
        void testLongWord() {
            // length 26 shifts by a full turn: nothing changes
            assertEquals(LOWER, ShiftDrillsChallenge.shiftWordsByLength(LOWER));
            // length 27: shift of 27 = 1
            assertEquals("b".repeat(27), ShiftDrillsChallenge.shiftWordsByLength("a".repeat(27)));
        }

        @Test
        void testSpacesAreKept() {
            assertEquals("b c d", ShiftDrillsChallenge.shiftWordsByLength("a b c"));
        }

        @Test
        void testLeadingTrailingAndDoubleSpacesAreKept() {
            assertEquals(" b ", ShiftDrillsChallenge.shiftWordsByLength(" a "));
            assertEquals("b  c", ShiftDrillsChallenge.shiftWordsByLength("a  b"));
        }

        @Test
        void testSameLetterDifferentWords() {
            assertEquals("b cc ddd", ShiftDrillsChallenge.shiftWordsByLength("a aa aaa"));
        }

        @Test
        void testWordLengthIsNotTheTextLength() {
            assertEquals("b b b", ShiftDrillsChallenge.shiftWordsByLength("a a a"));
        }

        @Test
        void testBigText() {
            StringBuilder text = new StringBuilder();
            StringBuilder expected = new StringBuilder();
            for (int i = 0; i < 100_000; i++) {
                if (i > 0) {
                    text.append(' ');
                    expected.append(' ');
                }
                text.append("abcd");
                expected.append("efgh");
            }
            assertEquals(expected.toString(), ShiftDrillsChallenge.shiftWordsByLength(text.toString()));
        }

        @Test
        void testOneHugeWord() {
            String word = "a".repeat(1_000_000);
            // 1,000,000 mod 26 = 14 -> 'o'
            assertEquals("o".repeat(1_000_000), ShiftDrillsChallenge.shiftWordsByLength(word));
        }
    }

    // ==========================================================
    // CHALLENGE 14: nextConsonants
    // ==========================================================
    @Nested
    class NextConsonantsTests {
        @Test
        void testExamples() {
            assertEquals("bcdfb", ShiftDrillsChallenge.nextConsonants("abcdz"));
            assertEquals("bfjpv", ShiftDrillsChallenge.nextConsonants("aeiou"));
            assertEquals("yzb", ShiftDrillsChallenge.nextConsonants("xyz"));
        }

        @Test
        void testEmpty() {
            assertEquals("", ShiftDrillsChallenge.nextConsonants(""));
        }

        @Test
        void testWholeAlphabet() {
            assertEquals("bcdffghjjklmnppqrstvvwxyzb", ShiftDrillsChallenge.nextConsonants(LOWER));
            assertEquals(buildExpected(), ShiftDrillsChallenge.nextConsonants(LOWER));
        }

        private String buildExpected() {
            StringBuilder sb = new StringBuilder();
            String vowels = "aeiou";
            for (char c = 'a'; c <= 'z'; c++) {
                char n = c;
                do {
                    n = n == 'z' ? 'a' : (char) (n + 1);
                } while (vowels.indexOf(n) >= 0);
                sb.append(n);
            }
            return sb.toString();
        }

        @Test
        void testConsonantBeforeAVowelSkipsIt() {
            assertEquals("f", ShiftDrillsChallenge.nextConsonants("d"));
            assertEquals("j", ShiftDrillsChallenge.nextConsonants("h"));
            assertEquals("p", ShiftDrillsChallenge.nextConsonants("n"));
            assertEquals("v", ShiftDrillsChallenge.nextConsonants("t"));
        }

        @Test
        void testConsonantBeforeAConsonant() {
            assertEquals("c", ShiftDrillsChallenge.nextConsonants("b"));
            assertEquals("h", ShiftDrillsChallenge.nextConsonants("g"));
            assertEquals("z", ShiftDrillsChallenge.nextConsonants("y"));
        }

        @Test
        void testVowelsGoToTheNextLetterWhichIsAConsonant() {
            assertEquals("b", ShiftDrillsChallenge.nextConsonants("a"));
            assertEquals("f", ShiftDrillsChallenge.nextConsonants("e"));
            assertEquals("j", ShiftDrillsChallenge.nextConsonants("i"));
            assertEquals("p", ShiftDrillsChallenge.nextConsonants("o"));
            assertEquals("v", ShiftDrillsChallenge.nextConsonants("u"));
        }

        @Test
        void testWrapFromZ() {
            assertEquals("b", ShiftDrillsChallenge.nextConsonants("z"));
            assertEquals("bb", ShiftDrillsChallenge.nextConsonants("zz"));
        }

        @Test
        void testNeverReturnsAVowel() {
            String result = ShiftDrillsChallenge.nextConsonants(LOWER.repeat(10));
            for (int i = 0; i < result.length(); i++) assertTrue("aeiou".indexOf(result.charAt(i)) < 0);
            assertEquals(260, result.length());
        }

        @Test
        void testEveryLetterHasItsOwnAnswer() {
            String expected = buildExpected();
            for (int i = 0; i < 26; i++) {
                assertEquals(String.valueOf(expected.charAt(i)),
                        ShiftDrillsChallenge.nextConsonants(String.valueOf((char) ('a' + i))));
            }
        }

        @Test
        void testWord() {
            assertEquals("jfmmp", ShiftDrillsChallenge.nextConsonants("hello"));
        }

        @Test
        void testBigText() {
            String text = randomText(LOWER, 1_000_000, 16);
            String result = ShiftDrillsChallenge.nextConsonants(text);
            String table = buildExpected();
            assertEquals(1_000_000, result.length());
            for (int i = 0; i < text.length(); i += 101) {
                assertEquals(table.charAt(text.charAt(i) - 'a'), result.charAt(i));
            }
        }
    }

    // ==========================================================
    // CHALLENGE 15: shiftAll
    // ==========================================================
    @Nested
    class ShiftAllTests {
        @Test
        void testExamples() {
            assertEquals("Ba0!", ShiftDrillsChallenge.shiftAll("Az9!", 1));
            assertEquals("z0 A1", ShiftDrillsChallenge.shiftAll("a1 B2", -1));
        }

        @Test
        void testEmpty() {
            assertEquals("", ShiftDrillsChallenge.shiftAll("", 3));
        }

        @Test
        void testZero() {
            assertEquals("Hello 123 !", ShiftDrillsChallenge.shiftAll("Hello 123 !", 0));
        }

        @Test
        void testOnlyDigits() {
            assertEquals("5678", ShiftDrillsChallenge.shiftAll("1234", 4));
            assertEquals("0", ShiftDrillsChallenge.shiftAll("7", 3));
        }

        @Test
        void testOnlyLetters() {
            assertEquals("Khoor", ShiftDrillsChallenge.shiftAll("Hello", 3));
        }

        @Test
        void testDigitsWrapByTenLettersByTwentySix() {
            // shift 13: digits +3 (13 mod 10), letters +13
            assertEquals("n4", ShiftDrillsChallenge.shiftAll("a1", 13));
            assertEquals("Z2", ShiftDrillsChallenge.shiftAll("M9", 13));
        }

        @Test
        void testShiftOf10KeepsDigitsAndMovesLetters() {
            assertEquals("k5 U0", ShiftDrillsChallenge.shiftAll("a5 K0", 10));
        }

        @Test
        void testShiftOf26KeepsLettersAndMovesDigits() {
            assertEquals("Hello 789", ShiftDrillsChallenge.shiftAll("Hello 123", 26));
        }

        @Test
        void testNegative() {
            assertEquals("Zy9", ShiftDrillsChallenge.shiftAll("Az0", -1));
            assertEquals("yz", ShiftDrillsChallenge.shiftAll("ab", -2));
        }

        @Test
        void testOtherCharactersStay() {
            assertEquals("-_ é\n!", ShiftDrillsChallenge.shiftAll("-_ é\n!", 9));
        }

        @Test
        void testNeighboursOfTheRanges() {
            // '/' is before '0', ':' after '9', '@' before 'A', '[' after 'Z', '`' before 'a', '{' after 'z'
            assertEquals("/:@[`{", ShiftDrillsChallenge.shiftAll("/:@[`{", 5));
        }

        @Test
        void testExtremeShifts() {
            // MAX mod 26 = 23, mod 10 = 7 ; MIN mod 26 = 2, mod 10 = 2
            assertEquals("x7", ShiftDrillsChallenge.shiftAll("a0", Integer.MAX_VALUE));
            assertEquals("c2", ShiftDrillsChallenge.shiftAll("a0", Integer.MIN_VALUE));
            assertEquals("X7", ShiftDrillsChallenge.shiftAll("A0", Integer.MAX_VALUE));
        }

        @Test
        void testRoundTrip() {
            String text = "Room 101, Floor 7: Zebra & Apple!";
            for (int n = -70; n <= 70; n++) {
                assertEquals(text, ShiftDrillsChallenge.shiftAll(ShiftDrillsChallenge.shiftAll(text, n), -n));
            }
        }

        @Test
        void testAgreesWithTheSmallerShifters() {
            String letters = "Hello World";
            String digits = "0123456789";
            assertEquals(ShiftDrillsChallenge.caesar(letters, 7), ShiftDrillsChallenge.shiftAll(letters, 7));
            assertEquals(ShiftDrillsChallenge.shiftDigits(digits, 7), ShiftDrillsChallenge.shiftAll(digits, 7));
            assertEquals(ShiftDrillsChallenge.caesar(letters, -11), ShiftDrillsChallenge.shiftAll(letters, -11));
            assertEquals(ShiftDrillsChallenge.shiftDigits(digits, -11), ShiftDrillsChallenge.shiftAll(digits, -11));
        }

        @Test
        void testBigText() {
            String text = randomText(LOWER + UPPER + "0123456789 ", 1_000_000, 17);
            String shifted = ShiftDrillsChallenge.shiftAll(text, 4);
            assertEquals(text.length(), shifted.length());
            assertEquals(text, ShiftDrillsChallenge.shiftAll(shifted, -4));
        }
    }
}