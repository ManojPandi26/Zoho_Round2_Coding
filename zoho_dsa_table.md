# 📚 𝙕𝙤𝙝𝙤 𝙎𝙤𝙛𝙩𝙬𝙖𝙧𝙚-𝘿𝙚𝙫𝙚𝙡𝙤𝙥𝙚𝙧 𝘿𝙎𝘼 𝘾𝙤𝙢𝙥𝙡𝙚𝙩𝙚 𝙍𝙚𝙛𝙚𝙧𝙚𝙣𝙘𝙚

> A one-stop, exam-ready Markdown sheet covering every Data-Structure, Algorithm, Pattern-printing and Math trick that appears in Zoho coding rounds & interviews.

## 1 ️⃣ Complexity Analysis & Big-O

| Term | Best | Average | Worst | Space |
|------|------|---------|-------|-------|
| Constant (`O(1)`) | Direct access (hash, array index) |
| Logarithmic (`O(log n)`) | Binary search, tree split |
| Linear (`O(n)`) | Single scan/traversal |
| Linear-Log (`O(n log n)`) | Merge/Quick/Heap sort |
| Quadratic (`O(n²)`) | Double loops, naive DP |
| Exponential (`O(2ⁿ)`) | Brute-force subset, N-Queens |
| Factorial (`O(n!)`) | Permutations |

---
## 2 ️⃣ Core DSA Reference Table

### 2.1 Master Table

| **DSA Topic** | **Data Structures** | **Algorithms**                                                                                                                                                                                      | **Theorems/Concepts** | **Important Problems** |
|---------------|-------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|---------------------|----------------------|
| **Arrays** | • Static Arrays<br>• Dynamic Arrays<br>• 2D/Multi-dimensional Arrays<br>• Circular Arrays<br>• Sparse Arrays | • Linear Search<br> • Binary Search<br>• Kadane's Algorithm<br>• Dutch National Flag<br>• Moore's Voting Algorithm<br>• Two Pointer Technique<br>• Sliding Window<br>• Prefix Sum<br>• Quick Select | • Array Rotation Properties<br>• Subarray vs Subsequence<br>• Maximum Subarray Theorem<br>• Pigeonhole Principle | • Maximum Subarray Sum<br>• Array Rotation<br>• Find Missing Number<br>• Merge Intervals<br>• Trapping Rain Water<br>• Stock Buy Sell<br>• Majority Element<br>• Product of Array Except Self<br>• Container With Most Water<br>• 3Sum Problem |
| **Strings** | • Character Arrays<br>• StringBuilder/StringBuffer<br>• Trie (Prefix Tree)<br>• Suffix Array<br>• Rolling Hash | • KMP Algorithm<br>• Rabin-Karp Algorithm<br>• Boyer-Moore Algorithm<br>• Z Algorithm<br>• Manacher's Algorithm<br>• Aho-Corasick<br>• Pattern Matching<br>• String Hashing                         | • String Matching Theory<br>• Failure Function (KMP)<br>• Palindrome Properties<br>• Lexicographical Ordering<br>• String Compression Theory | • Longest Palindromic Substring<br>• Valid Anagram<br>• Group Anagrams<br>• Longest Common Prefix<br>• String to Integer (atoi)<br>• Regular Expression Matching<br>• Wildcard Pattern Matching<br>• Edit Distance<br>• Word Break<br>• Minimum Window Substring |
| **Pattern Problems** | • Matrix Patterns<br>• Number Patterns<br>• Character Patterns | • Pattern Generation<br>• Matrix Traversal<br>• Spiral Matrix<br>• Zigzag Pattern<br>• Diamond Pattern<br>• Number Pyramids                                                                         | • Mathematical Patterns<br>• Geometric Progressions<br>• Arithmetic Progressions<br>• Fibonacci Series Properties | • Print all patterns (Stars, Numbers)<br>• Spiral Matrix Traversal<br>• Rotate Matrix 90°<br>• Set Matrix Zeroes<br>• Search in 2D Matrix<br>• Number Pattern Programs<br>• Character Diamond Patterns<br>• Pascal's Triangle |
| **Linked Lists** | • Singly Linked List<br>• Doubly Linked List<br>• Circular Linked List<br>• Skip List | • Floyd's Cycle Detection<br>• List Reversal<br>• Merge Two Sorted Lists<br>• Fast & Slow Pointers<br>• List Intersection                                                                           | • Floyd's Theorem (Cycle Detection)<br>• Tortoise and Hare Algorithm<br>• Mathematical Properties of Cycles | • Reverse Linked List<br>• Detect Cycle in List<br>• Merge K Sorted Lists<br>• Remove Nth Node from End<br>• Add Two Numbers<br>• Copy List with Random Pointer<br>• Flatten Multilevel List<br>• LRU Cache Implementation |
| **Stacks & Queues** | • Array-based Stack/Queue<br>• Linked List-based<br>• Circular Queue<br>• Priority Queue<br>• Deque | • Balanced Parentheses<br>• Infix to Postfix<br>• Next Greater Element<br>• Stack using Queues<br>• Queue using Stacks                                                                              | • LIFO/FIFO Principles<br>• Monotonic Stack/Queue<br>• Expression Evaluation Rules | • Valid Parentheses<br>• Largest Rectangle in Histogram<br>• Sliding Window Maximum<br>• Min Stack<br>• Implement Queue using Stacks<br>• Daily Temperatures<br>• Evaluate Reverse Polish Notation |
| **Trees** | • Binary Tree<br>• Binary Search Tree<br>• AVL Tree<br>• Segment Tree<br>• Fenwick Tree<br>• Trie<br>• Heap/Priority Queue | • Tree Traversals (In/Pre/Post/Level)<br>• BST Operations<br>• Tree Construction<br>• Lowest Common Ancestor<br>• Morris Traversal<br>• Tree Serialization                                          | • BST Properties<br>• Tree Height Balance<br>• Complete vs Perfect Tree<br>• Tree Reconstruction Theorem | • Maximum Depth of Binary Tree<br>• Validate BST<br>• Lowest Common Ancestor<br>• Path Sum Problems<br>• Serialize/Deserialize Tree<br>• Construct Tree from Traversals<br>• Diameter of Binary Tree<br>• Binary Tree Right Side View |
| **Graphs** | • Adjacency Matrix<br>• Adjacency List<br>• Edge List<br>• Weighted/Unweighted<br>• Directed/Undirected | • DFS (Depth-First Search)<br>• BFS (Breadth-First Search)<br>• Dijkstra's Algorithm<br>• Floyd-Warshall<br>• Kruskal's Algorithm<br>• Prim's Algorithm<br>• Topological Sort                       | • Graph Connectivity<br>• Shortest Path Properties<br>• Minimum Spanning Tree<br>• Strong Connectivity<br>• Bipartite Graph Theory | • Number of Islands<br>• Course Schedule<br>• Word Ladder<br>• Clone Graph<br>• Graph Valid Tree<br>• Minimum Spanning Tree<br>• All Paths from Source to Target<br>• Detect Cycle in Graph |
| **Hashing** | • Hash Table<br>• HashMap<br>• HashSet<br>• Bloom Filter<br>• Consistent Hashing | • Hash Function Design<br>• Collision Resolution<br>• Robin Hood Hashing<br>• Cuckoo Hashing<br>• Linear/Quadratic Probing                                                                          | • Load Factor Theory<br>• Hash Function Properties<br>• Birthday Paradox<br>• Universal Hashing | • Two Sum<br>• Group Anagrams<br>• Longest Substring Without Repeating<br>• Top K Frequent Elements<br>• Design HashMap<br>• Contains Duplicate<br>• First Unique Character |
| **Sorting & Searching** | • Arrays for sorting<br>• Comparison-based structures<br>• Non-comparison structures | • Bubble, Selection, Insertion Sort<br>• Merge Sort<br>• Quick Sort<br>• Heap Sort<br>• Cyclic Sort<br>• Counting Sort<br>• Radix Sort<br>• Binary Search variations                                | • Comparison Sort Lower Bound<br>• Master Theorem<br>• Divide and Conquer<br>• Stability in Sorting | • Sort Colors (Dutch Flag)<br>• Merge K Sorted Arrays<br>• Search in Rotated Array<br>• Find Peak Element<br>• Kth Largest Element<br>• Search 2D Matrix<br>• First Bad Version |
| **Dynamic Programming** | • Memoization Table<br>• DP Array/Matrix<br>• State Space | • Top-down (Memoization)<br>• Bottom-up (Tabulation)<br>• State Transition<br>• Optimal Substructure                                                                                                | • Principle of Optimality<br>• Overlapping Subproblems<br>• Bellman's Principle<br>• Optimal Substructure Property | • Fibonacci Numbers<br>• Climbing Stairs<br>• Coin Change<br>• Longest Increasing Subsequence<br>• 0/1 Knapsack<br>• Edit Distance<br>• Longest Common Subsequence<br>• House Robber<br>• Maximum Product Subarray |
| **Recursion & Backtracking** | • Call Stack<br>• State Space Tree<br>• Decision Tree | • Recursive Algorithms<br>• Backtracking Template<br>• Pruning Techniques<br>• Memoization                                                                                                          | • Recursion Tree Analysis<br>• Base Case Design<br>• State Space Reduction | • Generate Parentheses<br>• N-Queens<br>• Sudoku Solver<br>• Permutations<br>• Combinations<br>• Word Search<br>• Rat in Maze<br>• Subsets Generation |
| **Greedy Algorithms** | • Priority Structures<br>• Interval Structures | • Activity Selection<br>• Huffman Coding<br>• Fractional Knapsack<br>• Job Scheduling<br>• Minimum Coins                                                                                            | • Greedy Choice Property<br>• Optimal Substructure<br>• Exchange Argument<br>• Matroid Theory | • Activity Selection<br>• Meeting Rooms<br>• Gas Station<br>• Jump Game<br>• Minimum Number of Arrows<br>• Non-overlapping Intervals |
| **Bit Manipulation** | • Bit Arrays<br>• Bitset | • Bit Operations (AND, OR, XOR)<br>• Bit Masking<br>• Brian Kernighan's Algorithm<br>• Bit Counting                                                                                                 | • XOR Properties<br>• Two's Complement<br>• Bit Manipulation Identities<br>• Power of 2 Properties | • Single Number<br>• Number of 1 Bits<br>• Counting Bits<br>• Power of Two<br>• Reverse Bits<br>• Missing Number (XOR)<br>• Bitwise AND of Numbers Range |
| **Mathematical Algorithms** | • Number Systems<br>• Prime Structures | • GCD/LCM Algorithms<br>• Sieve of Eratosthenes<br>• Modular Arithmetic<br>• Fast Exponentiation<br>• Extended Euclidean                                                                            | • Euclidean Algorithm<br>• Fermat's Little Theorem<br>• Chinese Remainder Theorem<br>• Number Theory Basics | • Happy Number<br>• Power of Three<br>• Excel Sheet Column Number<br>• Roman to Integer<br>• Factorial Trailing Zeroes<br>• Count Primes<br>• Palindrome Number |

---

## 3 ️⃣ Add-On Topics Frequently Observed in Zoho Rounds

1. Basic Object-Oriented Programming (class design, interfaces, polymorphism) in C++/Java.
2. Manual implementation of `atoi`, `strcmp`, `strcpy` without library calls.
3. Simple SQL queries & table design (1-NF/2-NF/3-NF).
4. Fundamentals of Memory Management & Pointers (C).
5. Basic Networking (HTTP methods, REST verbs) for product-based rounds.

---

## 4 ️⃣ Zoho-Specific Focus Areas

Weightage (empirically derived from recent reports):

• Arrays & Strings — **40 %**  
• Pattern-Printing — **25 %**  
• Elementary Math — **15 %**  
• Foundational DS (LL, Stack/Queue) — **20 %**

Key examiner preferences:

1. No STL / Collections — build data-structures from scratch.
2. Dry-run logic on sample I/O and explain edge-cases.
3. Emphasize time & space complexity verbally.
4. Write clean code in one go (minimal backspacing).


### Key Preparation Strategy:
- Master array manipulation techniques thoroughly
- Practice all types of pattern printing programs
- Focus on string processing and pattern matching
- Understand mathematical concepts and number theory
- Implement data structures from scratch
- Practice coding without using built-in library functions

### Common Zoho Interview Patterns:
- Array rotation and manipulation
- String pattern matching and processing
- Number patterns and mathematical sequences
- Basic sorting and searching implementations
- Simple tree and linked list problems
- Logical and mathematical puzzle solving

---

## 5 ️⃣ Practice-First Road-Map (4 Weeks)

Week 1:  
• Arrays (basic → advanced) — 25 LeetCode/HackerRank problems  
• Daily 3 pattern-printing questions

Week 2:  
• Strings & Hashing — KMP, Rabin-Karp, Palindrome tricks  
• Bit Manipulation warm-ups

Week 3:  
• Stacks/Queues + LinkedList classics  
• Recursion & Backtracking templates

Week 4:  
• Math & DP quick wins (Coin Change, LIS)  
• Two full-length mock tests (90-mins coding + 15 mins MCQ)

---

## 6 ️⃣ Useful Links

• Zoho Official Prep Guide (if available internally)  
• LeetCode Top-150  
• Geeks-for-Geeks Zoho Tag  
• Tufte DSA Handbook (PDF)  
• HackerRank Interview Preparation Kit

---

### _✨ Good luck—code, test, repeat!_

