package Strings;

import java.util.*;

/**
 * Question: Find the First non-repeating character in the string
 * Constraints:
 * i) if no such character exists return -1 (or null for Character return type).
 * ii) the comparison is case-sensitive.
 * iii) special characters and symbols are also counted.
 * Target: Time complexity - O(N) and Space complexity - O(1).
 */
public class FirstNonRepeatingCharacter {

    public static void main(String[] args) {
        // Test cases covering various scenarios
        String[] testCases = {
                "abcabd",           // 'c' and 'd' are non-repeating, first is 'c'
                "abccba",           // No non-repeating character
                "a",                // Single character
                "",                 // Empty string
                "aab",              // 'b' is non-repeating
                "abcdef",           // All unique, first is 'a'
                "AaBbCc",           // Case sensitive: all are unique
                "aA",               // Case sensitive: both unique, first is 'a'
                "123!@#123",        // Special chars: '!', '@', '#' are non-repeating
                "!!@@##",           // All repeating special chars
                "programming",      // 'p', 'o', 'a', 'i' are non-repeating, first is 'p'
                "aabbcc",           // All repeating
                "racecar"           // Palindrome with repeating chars except middle
        };

        System.out.println("=== Testing All Approaches ===");
        for (String test : testCases) {
            testAllMethods(test);
        }

        System.out.println("\n=== Performance Comparison ===");
        performanceTest();
    }

    private static void testAllMethods(String str) {
        System.out.println("\nInput: \"" + str + "\"");
        System.out.println("HashMap Two Pass: " + findFirstNonRepeatingHashMap(str));
        System.out.println("Array Frequency: " + findFirstNonRepeatingArray(str));
        System.out.println("LinkedHashMap: " + findFirstNonRepeatingLinkedHashMap(str));
        System.out.println("Single Pass: " + findFirstNonRepeatingSinglePass(str));
        System.out.println("Optimized Array: " + findFirstNonRepeatingOptimized(str));
        System.out.println("Index: " + findFirstNonRepeatingIndex(str));
    }

    /**
     * METHOD 1 - HashMap Two Pass Approach (Most Common)
     * @implNote
     * First pass: Count frequency of each character
     * Second pass: Find first character with frequency 1
     * @hidden
     * Time complexity - O(N) && Space complexity - O(K) where K is unique characters
     */
    private static Character findFirstNonRepeatingHashMap(String str) {
        if (str == null || str.isEmpty()) {
            return null; // Return null instead of -1 for Character type
        }

        // First pass: count frequencies
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char c : str.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        // Second pass: find first character with frequency 1
        for (char c : str.toCharArray()) {
            if (freqMap.get(c) == 1) {
                return c;
            }
        }

        return null; // No non-repeating character found
    }

    /**
     * METHOD 2 - Array Frequency Approach (O(1) Space for ASCII)
     * @implNote
     * Use array instead of HashMap for ASCII characters (256 possible values)
     * This achieves true O(1) space complexity for the constraint
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1) [fixed array size 256]
     */
    private static Character findFirstNonRepeatingArray(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }

        // Frequency array for all ASCII characters (0-255)
        int[] frequency = new int[256];

        // First pass: count frequencies
        for (char c : str.toCharArray()) {
            frequency[c]++;
        }

        // Second pass: find first character with frequency 1
        for (char c : str.toCharArray()) {
            if (frequency[c] == 1) {
                return c;
            }
        }

        return null;
    }

    /**
     * METHOD 3 - LinkedHashMap Approach (Maintains insertion order)
     * @implNote
     * LinkedHashMap maintains insertion order, so we can find first non-repeating
     * character by iterating through the map
     * @hidden
     * Time complexity - O(N) && Space complexity - O(K)
     */
    private static Character findFirstNonRepeatingLinkedHashMap(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }

        Map<Character, Integer> charCount = new LinkedHashMap<>();

        // Count frequencies while maintaining order
        for (char c : str.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }

        // Find first character with count 1
        for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        return null;
    }

    /**
     * METHOD 4 - Single Pass with Position Tracking
     * @implNote
     * Track both frequency and first occurrence position of each character
     * Use position to find the leftmost non-repeating character
     * @hidden
     * Time complexity - O(N) && Space complexity - O(K)
     */
    private static Character findFirstNonRepeatingSinglePass(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }

        Map<Character, int[]> charInfo = new HashMap<>(); // [frequency, first_index]

        // Single pass: collect frequency and first occurrence
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (charInfo.containsKey(c)) {
                charInfo.get(c)[0]++; // Increment frequency
            } else {
                charInfo.put(c, new int[]{1, i}); // [frequency=1, index=i]
            }
        }

        // Find character with frequency 1 and minimum index
        int minIndex = Integer.MAX_VALUE;
        Character result = null;

        for (Map.Entry<Character, int[]> entry : charInfo.entrySet()) {
            int[] info = entry.getValue();
            if (info[0] == 1 && info[1] < minIndex) {
                minIndex = info[1];
                result = entry.getKey();
            }
        }

        return result;
    }

    /**
     * METHOD 5 - Optimized Array with Early Termination
     * @implNote
     * Optimized version of array approach with some early termination possibilities
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1)
     */
    private static Character findFirstNonRepeatingOptimized(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }

        // Use arrays for frequency and first occurrence index
        int[] frequency = new int[256];
        int[] firstIndex = new int[256];
        Arrays.fill(firstIndex, -1); // Initialize with -1 (not found)

        // First pass: record frequency and first occurrence
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            frequency[c]++;
            if (firstIndex[c] == -1) {
                firstIndex[c] = i;
            }
        }

        // Find the character with frequency 1 and minimum first occurrence index
        int minIndex = Integer.MAX_VALUE;
        Character result = null;

        for (int i = 0; i < 256; i++) {
            if (frequency[i] == 1 && firstIndex[i] < minIndex) {
                minIndex = firstIndex[i];
                result = (char) i;
            }
        }

        return result;
    }

    /**
     * METHOD 6 - Return Index Instead of Character
     * @implNote
     * Sometimes it's useful to return the index of first non-repeating character
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1)
     */
    private static int findFirstNonRepeatingIndex(String str) {
        if (str == null || str.isEmpty()) {
            return -1;
        }

        int[] frequency = new int[256];

        // Count frequencies
        for (char c : str.toCharArray()) {
            frequency[c]++;
        }

        // Find first character with frequency 1
        for (int i = 0; i < str.length(); i++) {
            if (frequency[str.charAt(i)] == 1) {
                return i;
            }
        }

        return -1;
    }

    /**
     * METHOD 7 - Bit Manipulation Approach (For specific use cases)
     * @implNote
     * Use bit manipulation to track characters (works only for a-z or A-Z)
     * Not general purpose but interesting approach
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1)
     */
    private static Character findFirstNonRepeatingBitManipulation(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }

        // Only works for lowercase a-z (can be extended)
        long seen = 0L;      // Characters we've seen
        long repeated = 0L;  // Characters that appear more than once

        // Mark characters as seen or repeated
        for (char c : str.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                int bit = c - 'a';
                if ((seen & (1L << bit)) != 0) {
                    repeated |= (1L << bit); // Mark as repeated
                } else {
                    seen |= (1L << bit); // Mark as seen
                }
            }
        }

        // Find first non-repeated character
        for (char c : str.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                int bit = c - 'a';
                if ((repeated & (1L << bit)) == 0) {
                    return c;
                }
            }
        }

        return null;
    }

    /**
     * Performance testing method
     */
    private static void performanceTest() {
        String testString = "abcdefghijklmnopqrstuvwxyz" + "abcdefghijklmnopqrstuvwxy"; // 'z' is unique
        int iterations = 100000;

        // Test HashMap approach
        long start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            findFirstNonRepeatingHashMap(testString);
        }
        long hashMapTime = System.nanoTime() - start;

        // Test Array approach
        start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            findFirstNonRepeatingArray(testString);
        }
        long arrayTime = System.nanoTime() - start;

        System.out.println("HashMap approach: " + hashMapTime / 1_000_000 + " ms");
        System.out.println("Array approach: " + arrayTime / 1_000_000 + " ms");
        System.out.println("Array is " + String.format("%.2f", (double) hashMapTime / arrayTime) + "x faster");
    }

    /**
     * Original method signature implementation
     */
    private static Character findFirstNonRepeatingCharacter(String str) {
        return findFirstNonRepeatingArray(str); // Use the most efficient approach
    }

    /**
     * METHOD 8 - Stream API Approach (Modern Java)
     * @implNote
     * Functional programming approach using Java 8 streams
     * @hidden
     * Time complexity - O(N) && Space complexity - O(K)
     */
//    private static Character findFirstNonRepeatingStream(String str) {
//        if (str == null || str.isEmpty()) {
//            return null;
//        }
//
//        Map<Character, Long> charCount = str.chars()
//                .mapToObj(c -> (char) c)
//                .collect(LinkedHashMap::new,
//                        (map, c) -> map.merge(c, 1L, Long::sum),
//                        (map1, map2) -> {
//                            map2.forEach((k, v) -> map1.merge(k, v, Long::sum));
//                            return map1;
//                        });
//
//        return charCount.entrySet().stream()
//                .filter(entry -> entry.getValue() == 1)
//                .map(Map.Entry::getKey)
//                .findFirst()
//                .orElse(null);
//    }
}

/**
 * ANALYSIS OF APPROACHES:
 *
 * 1. ARRAY FREQUENCY (Best for constraints):
 *    - Time: O(N), Space: O(1) [fixed 256 array]
 *    - Pros: True O(1) space, fastest for ASCII characters
 *    - Cons: Limited to ASCII, uses more memory for small character sets
 *
 * 2. HASHMAP TWO PASS (Most versatile):
 *    - Time: O(N), Space: O(K) where K = unique characters
 *    - Pros: Works with Unicode, dynamic space usage
 *    - Cons: HashMap overhead, two passes through string
 *
 * 3. LINKEDHASHMAP (Good balance):
 *    - Time: O(N), Space: O(K)
 *    - Pros: Maintains insertion order, clean logic
 *    - Cons: Slightly more overhead than HashMap
 *
 * 4. SINGLE PASS (Interesting approach):
 *    - Time: O(N + K), Space: O(K)
 *    - Pros: Single pass through string
 *    - Cons: Additional pass through character map
 *
 * 5. OPTIMIZED ARRAY (Best performance):
 *    - Time: O(N), Space: O(1)
 *    - Pros: Single data structure, optimal for ASCII
 *    - Cons: Fixed space even for small inputs
 *
 * 6. BIT MANIPULATION (Special case):
 *    - Time: O(N), Space: O(1)
 *    - Pros: Very fast, minimal space
 *    - Cons: Limited to specific character sets (a-z)
 *
 * RECOMMENDATIONS:
 *
 * For the given constraints (O(N) time, O(1) space):
 * ✅ ARRAY FREQUENCY - Perfect fit, true O(1) space
 *
 * For general purpose:
 * ✅ HASHMAP TWO PASS - Most readable and versatile
 *
 * For performance-critical applications:
 * ✅ OPTIMIZED ARRAY - Best performance for ASCII text
 *
 * For modern Java codebases:
 * ✅ STREAM API - Functional programming style
 *
 * EDGE CASES HANDLED:
 * - Null input
 * - Empty string
 * - All characters repeating
 * - All characters unique
 * - Single character
 * - Case sensitivity (A ≠ a)
 * - Special characters and symbols
 * - Unicode characters (in HashMap approaches)
 */