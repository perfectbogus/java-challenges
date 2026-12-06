package dev.perfectbogus.characters;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

/**
 * 15 easy challenges about shifting characters with arithmetic.
 *
 * General rules:
 *  - Do the work with char arithmetic (c - 'a', (char) ('a' + n), c - '0', ...).
 *  - Shifts can be negative or huge (any int), so wrap around carefully.
 *  - Strings can be big (up to 1,000,000 characters), so do not use += on a String inside a loop.
 *  - Never modify the arguments (strings are immutable anyway, arrays are yours to keep intact).
 */
public class ShiftDrillsChallenge {

    // ---------------------------------------------------------------
    // Challenge 1: caesar
    // Shift every letter by `shift` places in the alphabet, wrapping around
    // (z + 1 = a). Keep upper/lower case. Other characters stay the same.
    // The shift can be negative, and can be any int (even Integer.MAX_VALUE).
    //
    // Example: ("Hello, World!", 3) -> "Khoor, Zruog!"
    //          ("abc", -1)          -> "zab"
    // ---------------------------------------------------------------
    private static final int N_LETTERS = 26;
    public static String caesar(String text, int shift) {
        int move = Math.floorMod(shift, N_LETTERS);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++){
            char c = text.charAt(i);
            if (c >= 'a' && c <= 'z') {
                char shifted = (char) ('a' + ((c - 'a' + move) % N_LETTERS));
                 sb.append(shifted);
            } else if (c >= 'A' && c <= 'Z'){
                char shifted = (char) ('A' + ((c - 'A' + move) % N_LETTERS));
                sb.append(shifted);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    // ---------------------------------------------------------------
    // Challenge 2: shiftDigits
    // The text only has digits. Add n to every digit, wrapping around after 9
    // (9 + 1 = 0). n can be negative or any int.
    //
    // Example: ("1290", 3) -> "4523"
    //          ("019", -1) -> "908"
    // ---------------------------------------------------------------
    public static String shiftDigits(String digits, int n) {
        int move = Math.floorMod(n, 10);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < digits.length(); i++) {
            char digit = digits.charAt(i);
            char shifted = (char)('0' + ((digit - '0' + move) % 10));
            sb.append(shifted);
        }
        return sb.toString();
    }

    // ---------------------------------------------------------------
    // Challenge 3: alphabetPositions
    // Replace every letter (upper or lower case) by its position in the
    // alphabet (a = 1 ... z = 26). Join the numbers with one space.
    // Everything that is not a letter is ignored. No letters -> "".
    //
    // Example: "Hello" -> "8 5 12 12 15"
    //          "a-Z!"  -> "1 26"
    // ---------------------------------------------------------------
    public static String alphabetPositions(String text) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            int value = transform(text.charAt(i));
            if (value != -1) {
                sb.append(value).append(" ");
            }
        }

        if (!sb.isEmpty()) {
            sb.setLength(sb.length() - 1);
        }

        return sb.toString();
    }

    private static int transform(char c) {
        if (c >= 'a' && c <= 'z') {
            return (int) c - 'a' + 1;
        } else if (c >= 'A' && c <= 'Z') {
            return (int) c - 'A' + 1;
        } else {
            return -1;
        }
    }

    // ---------------------------------------------------------------
    // Challenge 4: fromPositions
    // The opposite of challenge 3: the text has numbers from 1 to 26
    // separated by single spaces. Return the lowercase letters.
    // Empty text -> "".
    //
    // Example: "8 5 12 12 15" -> "hello"
    // ---------------------------------------------------------------
    public static String fromPositions(String codes) {
        if (codes.isEmpty()) return "";
        String[] parts = codes.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String s : parts) {
            int i = Integer.parseInt(s);
            sb.append((char)('a' + i - 1));
        }
        return sb.toString();
    }

    // ---------------------------------------------------------------
    // Challenge 5: incrementNumber
    // The text is a non-negative whole number (digits only, no leading zeros
    // except for "0" itself). Return that number plus one, as text.
    // The number can have 100,000 digits: do NOT convert it to int/long/BigInteger.
    //
    // Example: "1299" -> "1300"
    //          "999"  -> "1000"
    //          "0"    -> "1"
    // ---------------------------------------------------------------
    public static String incrementNumber(String number) {
        char[] d = number.toCharArray();
        int i = d.length - 1;
        while (i >= 0 && d[i] == '9') {
            d[i] = '0';
            i--;
        }
        if (i < 0) return "1" + new String(d);
        d[i]++;
        return new String(d);
    }

    public static String incrementNumberExtended(String number) {
        boolean plus = true;
        StringBuilder sb = new StringBuilder();
        for (int i = number.length() - 1; i >= 0; i--) {
            int value = number.charAt(i) - '0';
            if (plus) {
                value += 1;
            }
            if (value > 9) {
                sb.append(0);
                plus = true;
            } else {
                sb.append(value);
                plus = false;
            }
        }
        if (plus) sb.append(1);
        return sb.reverse().toString();
    }

    // ---------------------------------------------------------------
    // Challenge 6: addNumbers
    // Both texts are non-negative whole numbers (digits only, no leading zeros
    // except for "0" itself). Return their sum as text, without leading zeros.
    // They can have 100,000 digits: do NOT convert them to int/long/BigInteger.
    //
    // Example: ("999", "1")   -> "1000"
    //          ("58", "7")    -> "65"
    //          ("0", "0")     -> "0"
    // ---------------------------------------------------------------
    public static String addNumbers(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';
            sb.append((char)('0' + sum % 10));
            carry = sum / 10;
        }
        return sb.reverse().toString();
    }

    public static String addNumberByMemory(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';
            sb.append((char)('0' + sum % 10));
            carry = sum / 10;
        }
        return sb.reverse().toString();
    }

    // ---------------------------------------------------------------
    // Challenge 7: stepsBetween
    // Both characters are lowercase letters. Return how many steps forward
    // you need to go from `from` to reach `to`, wrapping around after z.
    // The answer is between 0 and 25.
    //
    // Example: ('a', 'd') -> 3
    //          ('x', 'b') -> 4
    //          ('d', 'a') -> 23
    //          ('c', 'c') -> 0
    // ---------------------------------------------------------------
    public static int stepsBetween(char from, char to) {
        int f = from - 'a';
        int t = to - 'a';
        return Math.floorMod(t - f, 26);
    }

    // ---------------------------------------------------------------
    // Challenge 8: letterCounts
    // Return an int array of length 26: position 0 counts the 'a's,
    // position 1 the 'b's ... position 25 the 'z's. Only lowercase letters
    // a-z are counted: ignore everything else (including uppercase letters).
    //
    // Example: "banana" -> index 0 (a) = 3, index 1 (b) = 1, index 13 (n) = 2,
    //          all the other positions are 0
    //          "aA!" -> only index 0 is 1 (the uppercase A is ignored)
    // ---------------------------------------------------------------
    public static int[] letterCounts(String text) {
        int[] counts = new int[26];
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'a' && c <= 'z') {
                counts[c - 'a']++;
            }
        }
        return counts;
    }

    // ---------------------------------------------------------------
    // Challenge 9: sortLetters
    // The text only has lowercase letters. Return its letters in alphabetical
    // order. It can have 1,000,000 letters (hint: you do not need a normal sort).
    //
    // Example: "banana" -> "aaabnn"
    //          ""       -> ""
    // ---------------------------------------------------------------
    public static String sortLetters(String text) {
        int[] counts = new int[26];
        for (int i = 0; i < text.length(); i++) {
            counts[text.charAt(i) - 'a']++;
        }
        StringBuilder sb = new StringBuilder(text.length());
        for (int k = 0; k < 26; k++) {
            for (int c = 0; c < counts[k]; c++) {
                sb.append((char) ('a' + k));
            }
        }
        return sb.toString();
    }

    public static String sortLettersExtended(String text) {
        PriorityQueue<Character> letters = new PriorityQueue<>();
        for (char c : text.toCharArray()) {
            letters.add(c);
        }
        StringBuilder sb = new StringBuilder();
        while (!letters.isEmpty()) {
            sb.append(letters.poll());
        }
        return sb.toString();
    }

    // ---------------------------------------------------------------
    // Challenge 10: isPangram
    // Return true if the text contains every letter from a to z at least once,
    // ignoring upper/lower case. Other characters are ignored.
    //
    // Example: "The quick brown fox jumps over the lazy dog" -> true
    //          "Hello world"                                  -> false
    // ---------------------------------------------------------------
    public static boolean isPangram(String text) {
        int[] letters = new int[26];
        for (char c : text.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                letters[c - 'a']++;
            }
            if (c >= 'A' && c <= 'Z') {
                letters[c - 'A']++;
            }
        }
        for (int count : letters) {
            if (count == 0) return false;
        }
        return true;
    }

    // ---------------------------------------------------------------
    // Challenge 11: circularDistance
    // Both texts have the same length and only lowercase letters. The distance
    // between two letters is the shortest way around the alphabet circle
    // (a and z are neighbours, so their distance is 1). Return the sum of the
    // distances of the letters that are in the same position.
    //
    // Example: ("abc", "abc") -> 0
    //          ("a", "z")     -> 1
    //          ("az", "za")   -> 2
    //          ("abc", "xyz") -> 9
    // ---------------------------------------------------------------
    public static int circularDistance(String a, String b) {
        int total = 0;
        for (int i = 0; i < a.length(); i++) {
            int d = Math.abs(a.charAt(i) - b.charAt(i));
            total += Math.min(d, 26 - d);
        }
        return total;
    }

    // ---------------------------------------------------------------
    // Challenge 12: lettersFrom
    // `start` is a letter (upper or lower case). Return `count` consecutive
    // letters beginning with it, wrapping from z back to a (or Z back to A).
    // The case of `start` is kept. count can be 0 or up to 1,000,000.
    //
    // Example: ('x', 5) -> "xyzab"
    //          ('Y', 4) -> "YZAB"
    //          ('m', 0) -> ""
    // ---------------------------------------------------------------
    public static String lettersFrom(char start, int count) {
        StringBuilder sb = new StringBuilder();
        char base = start >= 'a' ? 'a' : 'A';
        for (int i = 0; i < count; i++) {
            sb.append((char)(base + (start - base + i) % 26));
        }
        return sb.toString();
    }

    public static String lettersFromExtended(char start, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            int c = 0;
            if (start >= 'a' && start <= 'z') {
                c = 'a' + (start - 'a' + i) % 26;
            } else if (start >= 'A' && start <= 'Z'){
                c = 'A' + (start - 'A' + i) % 26;
            }
            sb.append((char)c);
        }
        return sb.toString();
    }

    // ---------------------------------------------------------------
    // Challenge 13: shiftWordsByLength
    // The text has lowercase words separated by single spaces (it can be
    // empty). Shift every letter of a word forward by the LENGTH of that
    // word, wrapping around after z. Spaces stay.
    //
    // Example: "abc de" -> "def fg"
    //          "xyz"    -> "abc"
    //          "a b"    -> "b c"
    // ---------------------------------------------------------------
    public static String shiftWordsByLength(String text) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < text.length()) {
            if (text.charAt(i) == ' ') {
                sb.append(' ');
                i++;
                continue;
            }
            int j = i;
            while (j < text.length() && text.charAt(j) != ' ') j++;
            int len = j -i;
            for (int k = i; k < j; k++) {
                char c = text.charAt(k);
                sb.append((char) ('a' + (c - 'a' + len) % 26));
            }
            i = j;
        }
        return sb.toString();
    }

    // ---------------------------------------------------------------
    // Challenge 14: nextConsonants
    // The text only has lowercase letters. Replace every letter by the next
    // CONSONANT after it in the alphabet (vowels are a, e, i, o, u),
    // wrapping around after z. The letter itself never counts as "next".
    //
    // Example: "abcdz" -> "bcdfb"
    //          "aeiou" -> "bfjpv"
    //          "xyz"   -> "yzb"
    // ---------------------------------------------------------------
    public static String nextConsonants(String text) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            do {
                c = (c == 'z') ? 'a' : (char) (c + 1);
            } while ("aeiou".indexOf(c) >= 0);
            sb.append(c);
        }
        return sb.toString();
    }

    // ---------------------------------------------------------------
    // Challenge 15: shiftAll
    // Shift by n: lowercase letters inside a-z, uppercase letters inside A-Z
    // (case kept), digits inside 0-9. Each group wraps around by itself.
    // Everything else stays the same. n can be negative or any int.
    //
    // Example: ("Az9!", 1)   -> "Ba0!"
    //          ("a1 B2", -1) -> "z0 A1"
    // ---------------------------------------------------------------
    public static String shiftAll(String text, int n) {
        int letters = Math.floorMod(n, 26);
        int digits = Math.floorMod(n, 10);
        StringBuilder sb = new StringBuilder(text.length());
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'a' && c <= 'z') {
                sb.append((char) ('a' + (c - 'a' + letters) % 26));
            } else if (c >= 'A' && c <= 'Z') {
                sb.append((char) ('A' + (c - 'A' + letters) % 26));
            } else if (c >= '0' && c <= '9') {
                sb.append((char) ('0' + (c - '0' + digits) % 10));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
