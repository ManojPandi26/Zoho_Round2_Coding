package Patterns;

// ========== UNIVERSAL PATTERN TEMPLATE ==========

//Print * if:
//        - First row (i == 1)
//- Last row (i == n)
//- First column (j == 1)
//- Last column (j == col_count)
//Otherwise: print space

// Sequential: 1,2,3,4...
//print: counter++
//
//// Row-based: 1,2,3 then 1,2,3...
//print: j (column number)
//
//// Repeated: 1,22,333...
//print: i (row number)

public class PatternSolver {
    
    // TEMPLATE 1: Basic Pattern (Works for 80% patterns)
    static void basicPattern(int n) {
        for (int i = 1; i <= n; i++) {           // Row loop
            
            // Step 1: Print leading spaces (if needed)
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            
            // Step 2: Print main content (stars/numbers/letters)
            for (int j = 1; j <= 2*i - 1; j++) { // Adjust formula
                System.out.print("*");
            }
            
            // Step 3: Move to next line
            System.out.println();
        }
    }
    
    // TEMPLATE 2: Hollow Pattern Template
    static void hollowPattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                // Print * only at boundaries
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
    // TEMPLATE 3: Number Pattern Template
    static void numberPattern(int n) {
        int counter = 1; // For continuous numbers
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(counter++ + " ");
                // For row-based: print j instead of counter
                // For repeated: print i instead of counter
            }
            System.out.println();
        }
    }
    
    // TEMPLATE 4: Pyramid with Palindrome
    static void palindromePattern(int n) {
        for (int i = 1; i <= n; i++) {
            // Spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            
            // Increasing part
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            
            // Decreasing part
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }
            
            System.out.println();
        }
    }
    
    // TEMPLATE 5: Diamond Pattern (Upper + Lower)
    static void diamondPattern(int n) {
        // Upper half (including middle)
        for (int i = 1; i <= n; i++) {
            // Spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Stars
            for (int j = 1; j <= 2*i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        // Lower half
        for (int i = n - 1; i >= 1; i--) {
            // Spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Stars
            for (int j = 1; j <= 2*i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // TEMPLATE 6: Matrix Traversal (Spiral)
    static void spiralPattern(int n) {
        int[][] matrix = new int[n][n];
        
        int top = 0, bottom = n - 1;
        int left = 0, right = n - 1;
        int counter = 1;
        
        while (top <= bottom && left <= right) {
            // Left to right
            for (int i = left; i <= right; i++) {
                matrix[top][i] = counter++;
            }
            top++;
            
            // Top to bottom
            for (int i = top; i <= bottom; i++) {
                matrix[i][right] = counter++;
            }
            right--;
            
            // Right to left
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    matrix[bottom][i] = counter++;
                }
                bottom--;
            }
            
            // Bottom to top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    matrix[i][left] = counter++;
                }
                left++;
            }
        }
        
        // Print matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }
    
    // TEMPLATE 7: Alphabet Pattern
    static void alphabetPattern(int n) {
        for (int i = 1; i <= n; i++) {
            char ch = 'A';
            for (int j = 1; j <= i; j++) {
                System.out.print(ch);
                ch++; // Move to next character
            }
            System.out.println();
        }
    }
    
    // TEMPLATE 8: Binary Pattern (Alternating 0 and 1)
    static void binaryPattern(int n) {
        for (int i = 1; i <= n; i++) {
            int start = (i % 2 == 0) ? 0 : 1; // Alternate starting value
            for (int j = 1; j <= i; j++) {
                System.out.print(start);
                start = 1 - start; // Toggle between 0 and 1
            }
            System.out.println();
        }
    }
    
    // ========== DEBUGGING HELPER ==========
    // Use this to understand any pattern
    static void analyzePattern(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.print("Row " + i + ": ");
            System.out.print("Spaces=" + (n-i) + ", ");
            System.out.print("Elements=" + (2*i-1));
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        int n = 5;
        
        System.out.println("=== Basic Pyramid ===");
        basicPattern(n);
        
        System.out.println("\n=== Hollow Square ===");
        hollowPattern(4);
        
        System.out.println("\n=== Floyd's Triangle ===");
        numberPattern(4);
        
        System.out.println("\n=== Palindrome Pyramid ===");
        palindromePattern(4);
        
        System.out.println("\n=== Diamond ===");
        diamondPattern(4);
        
        System.out.println("\n=== Spiral Matrix ===");
        spiralPattern(4);
        
        System.out.println("\n=== Alphabet Triangle ===");
        alphabetPattern(4);
        
        System.out.println("\n=== Binary Pattern ===");
        binaryPattern(4);
        
        System.out.println("\n=== Pattern Analysis ===");
        analyzePattern(5);
    }
}