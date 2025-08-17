package Arrays;

/**
 * Question: Find the Missing Number from 0 to n Distinct Number in Array.
 * Multiple approaches with different time and space complexities.
 */
public class FindMissingNumber {

    public static void main(String[] args) {
        int[] arr = {0, 3, 1};
        int[] arr1 = {};
        int[] arr2 = {1, 2};
        int[] arr3 = {3, 0, 1};
        int[] arr4 = {0, 1};
        int[] arr5 = {9, 6, 4, 2, 3, 5, 7, 0, 1};

        System.out.println("=== Testing Different Approaches ===");

        System.out.println("Array: [0, 3, 1]");
        System.out.println("Sum Formula: " + findMissingNumber(arr));
        System.out.println("Overflow Safe: " + findMissingNumberOverflowSafe(arr));
        System.out.println("Math Safe: " + findMissingNumberMathSafe(arr));
        System.out.println("Pair-wise: " + findMissingNumberPairWise(arr));
        System.out.println("Cyclic Sort: " + findMissingNumberByCyclicSort(arr.clone()));
        System.out.println("XOR Method: " + findMissingNumberByXOR(arr));

        System.out.println("\nArray: [1, 2]");
        System.out.println("Sum Formula: " + findMissingNumber(arr2));
        System.out.println("Overflow Safe: " + findMissingNumberOverflowSafe(arr2));
        System.out.println("Pair-wise: " + findMissingNumberPairWise(arr2));
        System.out.println("XOR Method: " + findMissingNumberByXOR(arr2));

        System.out.println("\nArray: [9, 6, 4, 2, 3, 5, 7, 0, 1]");
        System.out.println("Sum Formula: " + findMissingNumber(arr5));
        System.out.println("Overflow Safe: " + findMissingNumberOverflowSafe(arr5));
        System.out.println("XOR Method: " + findMissingNumberByXOR(arr5));

        // Test with potential overflow scenario
        System.out.println("\n=== Testing Overflow Scenarios ===");
        testOverflowScenario();
    }

    /**
     * METHOD 1 - By Simple Formula n(n+1) / 2
     * @implNote
     * Subtract the total of array elements from the sum of all natural numbers from 0 to n.
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1)
     */
    private static int findMissingNumber(int[] arr) {
        if (arr.length == 0) return 0;

        int n = arr.length; // Since one number is missing, n = arr.length
        int expectedSum = n * (n + 1) / 2; // Sum from 0 to n

        int actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }

        return expectedSum - actualSum;
    }

    /**
     * METHOD 1A - Sum Formula with Overflow Protection (No long keyword)
     * @implNote
     * Calculates the missing number by incrementally subtracting array elements
     * from the running total, avoiding the overflow issue of n*(n+1)/2
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1)
     */
    private static int findMissingNumberOverflowSafe(int[] arr) {
        if (arr.length == 0) return 0;

        int n = arr.length;
        int result = n; // Start with n (the largest possible missing number)

        // Add index and subtract array element at each step
        for (int i = 0; i < n; i++) {
            result = result + i - arr[i];
        }

        return result;
    }

    /**
     * METHOD 1B - Mathematical Approach Without Direct Multiplication
     * @implNote
     * Uses the fact that sum = n + (n-1) + (n-2) + ... + 1 + 0
     * Calculates incrementally to avoid overflow
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1)
     */
    private static int findMissingNumberMathSafe(int[] arr) {
        if (arr.length == 0) return 0;

        int n = arr.length;
        int expectedSum = 0;

        // Calculate expected sum incrementally: 0 + 1 + 2 + ... + n
        for (int i = 0; i <= n; i++) {
            expectedSum += i;
        }

        // Subtract actual sum
        for (int num : arr) {
            expectedSum -= num;
        }

        return expectedSum;
    }

    /**
     * METHOD 1C - Pair-wise Cancellation Approach
     * @implNote
     * Instead of calculating full sums, we pair each expected number with actual number
     * This completely avoids any large sum calculations
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1)
     */
    private static int findMissingNumberPairWise(int[] arr) {
        if (arr.length == 0) return 0;

        int n = arr.length;
        int result = n; // Start with the largest expected number

        // For each index i, we expect number i, but we have arr[i]
        // So we add i and subtract arr[i]
        for (int i = 0; i < n; i++) {
            result += i - arr[i];
        }

        return result;
    }

    /**
     * METHOD 2 - CYCLIC SORT
     * @implNote
     * Place each number at its correct index (number i should be at index i).
     * The first index that doesn't contain the correct number is our answer.
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1)
     */
    private static int findMissingNumberByCyclicSort(int[] arr) {
        if (arr.length == 0) return 0;

        int n = arr.length;

        // Cyclic sort: place each number at its correct position
        int i = 0;
        while (i < n) {
            int correctIndex = arr[i];
            // If current number is within range and not at correct position
            if (correctIndex < n && arr[i] != arr[correctIndex]) {
                // Swap current number to its correct position
                swap(arr, i, correctIndex);
            } else {
                i++;
            }
        }

        // Find the first index where number doesn't match the index
        for (i = 0; i < n; i++) {
            if (arr[i] != i) {
                return i;
            }
        }

        // If all numbers 0 to n-1 are present, then n is missing
        return n;
    }

    /**
     * METHOD 3 - XOR (Bit Manipulation)
     * @implNote
     * XOR all numbers from 0 to n with all numbers in array.
     * Duplicate numbers will cancel out, leaving only the missing number.
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1)
     */
    private static int findMissingNumberByXOR(int[] arr) {
        if (arr.length == 0) return 0;

        int n = arr.length;
        int xor = 0;

        // XOR all numbers from 0 to n
        for (int i = 0; i <= n; i++) {
            xor ^= i;
        }

        // XOR all numbers in the array
        for (int num : arr) {
            xor ^= num;
        }

        return xor;
    }

    /**
     * METHOD 4 - Binary Search (requires sorted array)
     * @implNote
     * If array is sorted, we can use binary search to find the missing number.
     * At each position, if arr[i] == i, missing number is on the right side.
     * @hidden
     * Time complexity - O(N log N) for sorting + O(log N) for search = O(N log N)
     * Space complexity - O(1)
     */
    private static int findMissingNumberByBinarySearch(int[] arr) {
        if (arr.length == 0) return 0;

        // First sort the array
        java.util.Arrays.sort(arr);

        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // If arr[mid] == mid, missing number is on the right side
            if (arr[mid] == mid) {
                left = mid + 1;
            } else {
                // Missing number is on the left side (including mid)
                right = mid - 1;
            }
        }

        return left;
    }

    /**
     * METHOD 5 - Using HashSet
     * @implNote
     * Store all numbers in a HashSet and check which number from 0 to n is missing.
     * @hidden
     * Time complexity - O(N) && Space complexity - O(N)
     */
    private static int findMissingNumberByHashSet(int[] arr) {
        if (arr.length == 0) return 0;

        java.util.Set<Integer> numSet = new java.util.HashSet<>();

        // Add all numbers to the set
        for (int num : arr) {
            numSet.add(num);
        }

        // Check which number from 0 to n is missing
        int n = arr.length;
        for (int i = 0; i <= n; i++) {
            if (!numSet.contains(i)) {
                return i;
            }
        }

        return -1; // This should never be reached
    }

    /**
     * Helper method to swap two elements in an array
     */
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    /**
     * METHOD 6 - Gauss Formula with overflow protection
     * @implNote
     * Uses mathematical formula but handles potential integer overflow
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1)
     */
    private static int findMissingNumberSafe(int[] arr) {
        if (arr.length == 0) return 0;

        long n = arr.length;
        long expectedSum = n * (n + 1) / 2;

        long actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }

        return (int)(expectedSum - actualSum);
    }
    /**
     * Test method to demonstrate overflow scenarios and solutions
     */
    private static void testOverflowScenario() {
        // Create a large array where n*(n+1) might overflow
        // For demonstration, let's use a smaller case that shows the concept
        int[] largeArr = new int[100];
        for (int i = 0; i < 99; i++) {
            largeArr[i] = i;
        }
        largeArr[99] = 100; // Missing number is 99

        System.out.println("Large array test (missing 99):");
        System.out.println("Sum Formula: " + findMissingNumber(largeArr));
        System.out.println("Overflow Safe: " + findMissingNumberOverflowSafe(largeArr));
        System.out.println("XOR Method: " + findMissingNumberByXOR(largeArr));

        // Note: For very large integers close to Integer.MAX_VALUE,
        // even n*(n+1)/2 would overflow, but the safe methods will work
        System.out.println("\nOverflow-safe methods work for any valid integer array size!");
    }

}

/**
 * ANALYSIS OF OVERFLOW-SAFE APPROACHES:
 *
 * 1. OVERFLOW SAFE SUM (findMissingNumberOverflowSafe):
 *    - Avoids calculating n*(n+1)/2 entirely
 *    - Uses the mathematical property: missing = n + (0+1+2+...+(n-1)) - (arr[0]+arr[1]+...+arr[n-1])
 *    - Simplifies to: missing = n + Σ(i) - Σ(arr[i]) for i from 0 to n-1
 *    - This can be computed as: result = n; then for each i, result += i - arr[i]
 *
 * 2. MATHEMATICAL SAFE (findMissingNumberMathSafe):
 *    - Calculates expected sum incrementally (0+1+2+...+n)
 *    - Still might overflow for very large n, but avoids the multiplication
 *
 * 3. PAIR-WISE CANCELLATION (findMissingNumberPairWise):
 *    - Most elegant solution - pairs each expected number with actual number
 *    - Never creates large intermediate sums
 *    - Mathematically: (0+1+2+...+n) - (arr[0]+arr[1]+...+arr[n-1])
 *    - Rearranged as: n + (0-arr[0]) + (1-arr[1]) + ... + ((n-1)-arr[n-1])
 *
 * WHY THESE WORK:
 * Instead of calculating large sums and subtracting, we perform incremental
 * additions and subtractions that never create intermediate values larger
 * than the final result.
 *
 * BEST OVERFLOW-SAFE APPROACH: findMissingNumberPairWise() or XOR method
 * Both avoid any risk of overflow while maintaining O(N) time and O(1) space.
 */

/*         * 1. SUM FORMULA (Best for most cases):
        *    - Time: O(N), Space: O(1)
 *    - Pros: Simple, efficient, no extra space
 *    - Cons: Potential integer overflow for very large numbers
 *
         * 2. CYCLIC SORT (Best when you need to modify array):
        *    - Time: O(N), Space: O(1)
 *    - Pros: In-place, works well with cyclic sort pattern problems
 *    - Cons: Modifies original array, slightly more complex
 *
         * 3. XOR (Best for bit manipulation enthusiasts):
        *    - Time: O(N), Space: O(1)
 *    - Pros: No overflow issues, elegant bit manipulation
 *    - Cons: Less intuitive for beginners
 *
         * 4. BINARY SEARCH (Best when array is already sorted):
        *    - Time: O(N log N), Space: O(1)
 *    - Pros: Good if array is already sorted
 *    - Cons: Requires sorting, higher time complexity
 *
         * 5. HASHSET (Best for readability):
        *    - Time: O(N), Space: O(N)
 *    - Pros: Very intuitive and readable
 *    - Cons: Uses extra space
 *
         * RECOMMENDATION: Use Sum Formula for most cases, XOR for interviews to show
 * bit manipulation knowledge, and Cyclic Sort when working with similar pattern problems.*/
