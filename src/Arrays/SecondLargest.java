package Arrays;

import java.util.*;

/**
 * Question: Find the Second Largest element in the array
 * Constraints:
 * i) if array contains only one or no elements return -1
 * ii) if all elements are same, return that specific element
 * iii) if the array has duplicates but a valid distinct second largest exists, return the second largest.
 */
public class SecondLargest {

    public static void main(String[] args) {
        // Test cases covering all scenarios
        int[] arr1 = {2, 5, 3, 5, 6};          // Normal case with duplicates
        int[] arr2 = {};                        // Empty array
        int[] arr3 = {5};                       // Single element
        int[] arr4 = {7, 7, 7, 7};             // All same elements
        int[] arr5 = {1, 2};                    // Two distinct elements
        int[] arr6 = {5, 5};                    // Two same elements
        int[] arr7 = {9, 1, 8, 2, 7, 3, 6, 4, 5}; // All distinct
        int[] arr8 = {-1, -3, -2, -5};         // All negative numbers
        int[] arr9 = {Integer.MAX_VALUE, Integer.MIN_VALUE}; // Extreme values

        System.out.println("=== Testing All Approaches ===");
        testAllMethods("Normal case [2,5,3,5,6]", arr1);
        testAllMethods("Empty array []", arr2);
        testAllMethods("Single element [5]", arr3);
        testAllMethods("All same [7,7,7,7]", arr4);
        testAllMethods("Two distinct [1,2]", arr5);
        testAllMethods("Two same [5,5]", arr6);
        testAllMethods("All distinct [9,1,8,2,7,3,6,4,5]", arr7);
        testAllMethods("Negative numbers [-1,-3,-2,-5]", arr8);
        testAllMethods("Extreme values", arr9);
    }

    private static void testAllMethods(String testCase, int[] arr) {
        System.out.println("\n" + testCase + ":");
        System.out.println("Single Pass: " + secondLargestSinglePass(arr));
        System.out.println("Two Pass: " + secondLargestTwoPass(arr));
        System.out.println("Sorting: " + secondLargestBySorting(arr.clone()));
        System.out.println("Set Approach: " + secondLargestBySet(arr));
        System.out.println("Stream API: " + secondLargestByStream(arr));
    }

    /**
     * METHOD 1 - Single Pass Approach (Optimized version of original)
     * @implNote
     * Traverse array once, maintain largest and second largest
     * Handle all edge cases including duplicates and same elements
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1)
     */
    private static int secondLargestSinglePass(int[] arr) {
        if (arr.length == 0 || arr.length == 1) {
            return -1;
        }

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        boolean foundDistinct = false;

        for (int num : arr) {
            if (num > max) {
                // Update second max only if current max is valid
                if (max != Integer.MIN_VALUE) {
                    secondMax = max;
                    foundDistinct = true;
                }
                max = num;
            } else if (num > secondMax && num != max) {
                secondMax = num;
                foundDistinct = true;
            }
        }

        // If no distinct second largest found, all elements are same
        if (!foundDistinct) {
            return max; // Return the same element as per constraint ii
        }

        return secondMax;
    }

    /**
     * METHOD 2 - Two Pass Approach
     * @implNote
     * First pass: Find the maximum element
     * Second pass: Find the largest element that's smaller than maximum
     * @hidden
     * Time complexity - O(N) && Space complexity - O(1)
     */
    private static int secondLargestTwoPass(int[] arr) {
        if (arr.length == 0 || arr.length == 1) {
            return -1;
        }

        // First pass: Find maximum
        int max = Integer.MIN_VALUE;
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }

        // Second pass: Find second largest
        int secondMax = Integer.MIN_VALUE;
        boolean foundSecond = false;

        for (int num : arr) {
            if (num > secondMax && num < max) {
                secondMax = num;
                foundSecond = true;
            }
        }

        // If no second largest found, all elements are same
        if (!foundSecond) {
            return max;
        }

        return secondMax;
    }

    /**
     * METHOD 3 - Sorting Approach
     * @implNote
     * Sort array in descending order and find second distinct element
     * @hidden
     * Time complexity - O(N log N) && Space complexity - O(1) for in-place sort
     */
    private static int secondLargestBySorting(int[] arr) {
        if (arr.length == 0 || arr.length == 1) {
            return -1;
        }

        // Sort in descending order
        Arrays.sort(arr);
        int n = arr.length;

        // Find second distinct element from the end
        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] != arr[n - 1]) {
                return arr[i]; // Found second largest
            }
        }

        // All elements are same
        return arr[n - 1];
    }

    /**
     * METHOD 4 - Using TreeSet (Automatically handles duplicates)
     * @implNote
     * TreeSet maintains sorted unique elements
     * @hidden
     * Time complexity - O(N log N) && Space complexity - O(N)
     */
    private static int secondLargestBySet(int[] arr) {
        if (arr.length == 0 || arr.length == 1) {
            return -1;
        }

        TreeSet<Integer> uniqueElements = new TreeSet<>();

        // Add all elements to TreeSet (duplicates automatically removed)
        for (int num : arr) {
            uniqueElements.add(num);
        }

        // If only one unique element, all are same
        if (uniqueElements.size() == 1) {
            return uniqueElements.last();
        }

        // Remove the largest and return the new largest (which is second largest)
        uniqueElements.pollLast();
        return uniqueElements.last();
    }

    /**
     * METHOD 5 - Using Java 8 Streams
     * @implNote
     * Modern approach using streams for functional programming style
     * @hidden
     * Time complexity - O(N log N) && Space complexity - O(N)
     */
    private static int secondLargestByStream(int[] arr) {
        if (arr.length == 0 || arr.length == 1) {
            return -1;
        }

        // Get distinct elements sorted in descending order
        List<Integer> distinctSorted = Arrays.stream(arr)
                .distinct()
                .boxed()
                .sorted((a, b) -> Integer.compare(b, a))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);

        // If only one unique element, all are same
        if (distinctSorted.size() == 1) {
            return distinctSorted.get(0);
        }

        // Return second element (second largest)
        return distinctSorted.get(1);
    }

    /**
     * METHOD 6 - Optimized Single Pass with Early Termination
     * @implNote
     * Enhanced version that can terminate early in some cases
     * @hidden
     * Time complexity - O(N) average, can be better in some cases && Space complexity - O(1)
     */
    private static int secondLargestOptimized(int[] arr) {
        if (arr.length == 0 || arr.length == 1) {
            return -1;
        }

        int max = arr[0];
        int secondMax = Integer.MIN_VALUE;
        boolean foundDistinct = false;

        for (int i = 1; i < arr.length; i++) {
            int num = arr[i];

            if (num > max) {
                secondMax = max;
                max = num;
                foundDistinct = true;
            } else if (num > secondMax && num != max) {
                secondMax = num;
                foundDistinct = true;
            }
        }

        return foundDistinct ? secondMax : max;
    }

    /**
     * METHOD 7 - Using PriorityQueue (Min-Heap of size 2)
     * @implNote
     * Maintain a min-heap of size 2 containing the two largest distinct elements
     * @hidden
     * Time complexity - O(N log 2) = O(N) && Space complexity - O(1)
     */
    private static int secondLargestByHeap(int[] arr) {
        if (arr.length == 0 || arr.length == 1) {
            return -1;
        }

        // Min-heap to store at most 2 largest distinct elements
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        Set<Integer> seen = new HashSet<>();

        for (int num : arr) {
            if (seen.contains(num)) {
                continue; // Skip duplicates
            }
            seen.add(num);

            heap.offer(num);
            if (heap.size() > 2) {
                heap.poll(); // Remove smallest to keep only 2 largest
            }
        }

        if (heap.size() == 1) {
            return heap.peek(); // All elements were same
        }

        return heap.peek(); // Smallest of the 2 largest = second largest
    }

    /**
     * METHOD 8 - Tournament Style Approach
     * @implNote
     * Divide and conquer approach like tournament bracket
     * @hidden
     * Time complexity - O(N) && Space complexity - O(log N) for recursion
     */
    private static int secondLargestTournament(int[] arr) {
        if (arr.length == 0 || arr.length == 1) {
            return -1;
        }

        int[] result = findTwoLargest(arr, 0, arr.length - 1);
        return result[0] == result[1] ? result[0] : result[1]; // Handle same elements case
    }

    private static int[] findTwoLargest(int[] arr, int left, int right) {
        // Base case: single element
        if (left == right) {
            return new int[]{arr[left], Integer.MIN_VALUE};
        }

        // Base case: two elements
        if (right - left == 1) {
            if (arr[left] > arr[right]) {
                return new int[]{arr[left], arr[right]};
            } else if (arr[right] > arr[left]) {
                return new int[]{arr[right], arr[left]};
            } else {
                return new int[]{arr[left], arr[left]}; // Same elements
            }
        }

        // Divide
        int mid = left + (right - left) / 2;
        int[] leftResult = findTwoLargest(arr, left, mid);
        int[] rightResult = findTwoLargest(arr, mid + 1, right);

        // Combine results
        List<Integer> candidates = new ArrayList<>();
        candidates.add(leftResult[0]);
        if (leftResult[1] != Integer.MIN_VALUE) candidates.add(leftResult[1]);
        candidates.add(rightResult[0]);
        if (rightResult[1] != Integer.MIN_VALUE) candidates.add(rightResult[1]);

        // Remove duplicates and sort
        candidates = candidates.stream().distinct().sorted((a, b) -> b - a).collect(ArrayList::new, ArrayList::add, ArrayList::addAll);

        if (candidates.size() == 1) {
            return new int[]{candidates.get(0), candidates.get(0)};
        }
        return new int[]{candidates.get(0), candidates.get(1)};
    }
}

/**
 * ANALYSIS OF APPROACHES:
 *
 * 1. SINGLE PASS (Best for most cases):
 *    - Time: O(N), Space: O(1)
 *    - Pros: Most efficient, single traversal
 *    - Cons: Slightly complex logic for edge cases
 *
 * 2. TWO PASS (Most readable):
 *    - Time: O(N), Space: O(1)
 *    - Pros: Simple logic, easy to understand
 *    - Cons: Two traversals (still O(N))
 *
 * 3. SORTING (Good for additional operations):
 *    - Time: O(N log N), Space: O(1)
 *    - Pros: Simple, works well if you need sorted array later
 *    - Cons: Higher time complexity
 *
 * 4. TREESET (Best for multiple queries):
 *    - Time: O(N log N), Space: O(N)
 *    - Pros: Handles duplicates elegantly, good for multiple operations
 *    - Cons: Extra space, higher time complexity
 *
 * 5. STREAMS (Most modern):
 *    - Time: O(N log N), Space: O(N)
 *    - Pros: Functional style, very readable
 *    - Cons: Higher complexity, more memory
 *
 * 6. HEAP APPROACH (Good for k-largest problems):
 *    - Time: O(N), Space: O(1)
 *    - Pros: Easily extendable to k-th largest
 *    - Cons: Overhead of heap operations
 *
 * 7. TOURNAMENT (Educational):
 *    - Time: O(N), Space: O(log N)
 *    - Pros: Divide and conquer approach
 *    - Cons: Recursion overhead, complex implementation
 *
 * RECOMMENDATION:
 * - Use Single Pass for production (most efficient)
 * - Use Two Pass for readability
 * - Use TreeSet/Streams for modern Java style
 * - Use Heap approach if you might need k-th largest later
 */