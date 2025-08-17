package Strings;

/**
 * Question: Check the given string is a valid palindrome
 * Constraints:
 * i) ignore case sensitivity
 * ii) ignore all non-alphabetic characters
 * iii) ignore white spaces.
 */
public class ValidPalindrome {
    public static void main(String[] args) {
        // Test cases covering all scenarios
        String[] testCases = {
                "abcdefg",                    // Simple non-palindrome
                "a@13b*9A",                   // Non-palindrome with special chars
                "A man a plan a canal Panama", // Classic palindrome with spaces
                "race a car",                 // Non-palindrome with spaces
                "",                           // Empty string
                "a",                          // Single character
                "Aa",                         // Two same characters different case
                "ab",                         // Two different characters
                "A@a",                        // Palindrome with special char
                "12321",                      // Numbers only (should be true as no alphabetic chars)
                "!@#$%",                      // Special chars only
                "Was it a car or a cat I saw?", // Complex palindrome
                "Madam",                      // Simple palindrome
                "No 'x' in Nixon",           // Non-palindrome with punctuation
                "Mr. Owl ate my metal worm"   // Complex palindrome
        };

        System.out.println("=== Testing All Approaches ===");
        for (String test : testCases) {
            testAllMethods(test);
        }
    }

    private static void testAllMethods(String str) {
        System.out.println("\nInput: \"" + str + "\"");
        System.out.println("Two Pointer: " + isPalindromeTwoPointer(str));
        System.out.println("StringBuilder: " + isPalindromeStringBuilder(str));
        System.out.println("Recursion: " + isPalindromeRecursive(str));
        System.out.println("Stream API: " + isPalindromeStream(str));
        System.out.println("Regex: " + isPalindromeRegex(str));
    }

    /**
     * METHOD 1 - Two Pointer Approach (Optimized version of original)
     * @implNote
     * Use two pointers from start and end, skip non-alphabetic characters
     * Compare characters while ignoring case
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1)
     */
    public static boolean isPalindromeTwoPointer(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            // Skip non-alphabetic characters from left
            while (left < right && !Character.isLetter(str.charAt(left))) {
                left++;
            }

            // Skip non-alphabetic characters from right
            while (left < right && !Character.isLetter(str.charAt(right))) {
                right--;
            }

            // Compare characters (case insensitive)
            if (Character.toLowerCase(str.charAt(left)) != Character.toLowerCase(str.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    /**
     * METHOD 2 - StringBuilder Approach
     * @implNote
     * Clean the string first by removing non-alphabetic chars and converting to lowercase
     * Then check if cleaned string equals its reverse
     * @hidden
     * Time complexity - O(N) && Space complexity - O(N)
     */
    public static boolean isPalindromeStringBuilder(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }

        // Clean the string: keep only alphabetic characters and convert to lowercase
        StringBuilder cleaned = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (Character.isLetter(c)) {
                cleaned.append(Character.toLowerCase(c));
            }
        }

        // Check if cleaned string equals its reverse
        String cleanedStr = cleaned.toString();
        String reversedStr = cleaned.reverse().toString();

        return cleanedStr.equals(reversedStr);
    }

    /**
     * METHOD 3 - Recursive Approach
     * @implNote
     * Recursively check palindrome by comparing first and last alphabetic characters
     * @hidden
     * Time complexity - O(N) && Space complexity - O(N) due to recursion stack
     */
    public static boolean isPalindromeRecursive(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        return isPalindromeRecursiveHelper(str, 0, str.length() - 1);
    }

    private static boolean isPalindromeRecursiveHelper(String str, int left, int right) {
        // Base case: pointers have crossed
        if (left >= right) {
            return true;
        }

        // Skip non-alphabetic characters from left
        if (!Character.isLetter(str.charAt(left))) {
            return isPalindromeRecursiveHelper(str, left + 1, right);
        }

        // Skip non-alphabetic characters from right
        if (!Character.isLetter(str.charAt(right))) {
            return isPalindromeRecursiveHelper(str, left, right - 1);
        }

        // Compare current characters (case insensitive)
        if (Character.toLowerCase(str.charAt(left)) != Character.toLowerCase(str.charAt(right))) {
            return false;
        }

        // Recursively check the remaining substring
        return isPalindromeRecursiveHelper(str, left + 1, right - 1);
    }

    /**
     * METHOD 4 - Java 8 Stream API Approach
     * @implNote
     * Use streams to filter and process characters, then check palindrome
     * @hidden
     * Time complexity - O(N) && Space complexity - O(N)
     */
    public static boolean isPalindromeStream(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }

        // Filter alphabetic characters and convert to lowercase
        String cleaned = str.chars()
                .filter(Character::isLetter)
                .mapToObj(c -> Character.toLowerCase((char) c))
                .map(String::valueOf)
                .reduce("", String::concat);

        // Check if cleaned string equals its reverse
        String reversed = new StringBuilder(cleaned).reverse().toString();
        return cleaned.equals(reversed);
    }

    /**
     * METHOD 5 - Regular Expression Approach
     * @implNote
     * Use regex to remove non-alphabetic characters, then check palindrome
     * @hidden
     * Time complexity - O(N) && Space complexity - O(N)
     */
    public static boolean isPalindromeRegex(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }

        // Remove all non-alphabetic characters and convert to lowercase
        String cleaned = str.replaceAll("[^a-zA-Z]", "").toLowerCase();

        // Check if cleaned string equals its reverse
        String reversed = new StringBuilder(cleaned).reverse().toString();
        return cleaned.equals(reversed);
    }

    /**
     * METHOD 6 - Character Array Approach
     * @implNote
     * Convert to char array for potentially faster character access
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1) excluding input
     */
    public static boolean isPalindromeCharArray(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }

        char[] chars = str.toCharArray();
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            // Skip non-alphabetic characters from left
            while (left < right && !Character.isLetter(chars[left])) {
                left++;
            }

            // Skip non-alphabetic characters from right
            while (left < right && !Character.isLetter(chars[right])) {
                right--;
            }

            // Compare characters (case insensitive)
            if (Character.toLowerCase(chars[left]) != Character.toLowerCase(chars[right])) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    /**
     * METHOD 7 - ASCII Optimization Approach
     * @implNote
     * Use bit manipulation for case conversion (faster than Character.toLowerCase)
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1)
     */
    public static boolean isPalindromeASCII(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            char leftChar = str.charAt(left);
            char rightChar = str.charAt(right);

            // Skip non-alphabetic characters from left
            if (!isAlphabetic(leftChar)) {
                left++;
                continue;
            }

            // Skip non-alphabetic characters from right
            if (!isAlphabetic(rightChar)) {
                right--;
                continue;
            }

            // Convert to lowercase using bit manipulation (faster)
            if (toLowerCase(leftChar) != toLowerCase(rightChar)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    // Helper method for ASCII optimization
    private static boolean isAlphabetic(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    // Helper method for fast case conversion
    private static char toLowerCase(char c) {
        return (c >= 'A' && c <= 'Z') ? (char) (c + 32) : c;
    }

    /**
     * METHOD 8 - Stack-based Approach (Educational)
     * @implNote
     * Push first half of alphabetic characters to stack, compare with second half
     * @hidden
     * Time complexity - O(N) && Space complexity - O(N)
     */
    public static boolean isPalindromeStack(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }

        // First pass: collect all alphabetic characters
        StringBuilder alphabetic = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (Character.isLetter(c)) {
                alphabetic.append(Character.toLowerCase(c));
            }
        }

        String cleaned = alphabetic.toString();
        int n = cleaned.length();

        // Use stack to store first half
        java.util.Stack<Character> stack = new java.util.Stack<>();

        // Push first half to stack
        for (int i = 0; i < n / 2; i++) {
            stack.push(cleaned.charAt(i));
        }

        // Compare second half with stack
        int start = (n % 2 == 0) ? n / 2 : n / 2 + 1; // Skip middle char for odd length
        for (int i = start; i < n; i++) {
            if (stack.isEmpty() || stack.pop() != cleaned.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    /**
     * METHOD 9 - Optimized Original (Fixed version)
     * @implNote
     * Your original method with proper case handling
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1)
     */
    public static boolean isPalindromeOriginalFixed(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }

        // Convert to lowercase once for the entire string
        str = str.toLowerCase();

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (!Character.isLetter(str.charAt(left))) {
                left++;
            } else if (!Character.isLetter(str.charAt(right))) {
                right--;
            } else if (str.charAt(left) != str.charAt(right)) {
                return false;
            } else {
                left++;
                right--;
            }
        }

        return true;
    }
}

/**
 * ANALYSIS OF APPROACHES:
 *
 * 1. TWO POINTER (Best for production):
 *    - Time: O(N), Space: O(1)
 *    - Pros: Most efficient, constant space, single pass
 *    - Cons: Slightly complex logic
 *
 * 2. STRINGBUILDER (Most readable):
 *    - Time: O(N), Space: O(N)
 *    - Pros: Clear separation of concerns, easy to debug
 *    - Cons: Extra space for cleaned string
 *
 * 3. RECURSIVE (Educational):
 *    - Time: O(N), Space: O(N) for call stack
 *    - Pros: Elegant, divide-and-conquer approach
 *    - Cons: Stack overhead, potential stack overflow for very long strings
 *
 * 4. STREAM API (Modern Java):
 *    - Time: O(N), Space: O(N)
 *    - Pros: Functional programming style, very readable
 *    - Cons: Higher memory usage, multiple passes through data
 *
 * 5. REGEX (Concise):
 *    - Time: O(N), Space: O(N)
 *    - Pros: Very concise, clear intent
 *    - Cons: Regex compilation overhead, extra string creation
 *
 * 6. ASCII OPTIMIZATION (Performance critical):
 *    - Time: O(N), Space: O(1)
 *    - Pros: Fastest character operations, minimal overhead
 *    - Cons: More complex, ASCII-specific
 *
 * 7. STACK-BASED (Educational):
 *    - Time: O(N), Space: O(N)
 *    - Pros: Demonstrates stack usage, clear algorithm
 *    - Cons: Unnecessary overhead for this problem
 *
 * RECOMMENDATIONS:
 * - Production: Two Pointer or ASCII Optimization
 * - Readability: StringBuilder or Regex
 * - Interviews: Two Pointer (shows optimal space usage)
 * - Modern Java: Stream API
 * - Learning: Recursive approach
 *
 * COMMON MISTAKES FIXED:
 * - Case sensitivity handled properly (toLowerCase vs charAt comparison)
 * - Non-alphabetic character skipping logic
 * - Edge cases: null, empty string, single character
 * - Proper pointer movement in two-pointer approach
 */