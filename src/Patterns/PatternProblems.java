package Patterns;


public class PatternProblems {
    
    public static void main(String[] args) {
        int n = 4;

        // Uncomment the pattern you want to test
        
        // ========== STAR PATTERNS ==========
        // pattern1(n);  // Right-angled triangle
        // pattern2(n);  // Inverted right-angled triangle
        // pattern3(n);  // Right-aligned triangle
        // pattern4(n);  // Inverted right-aligned triangle
        // pattern5(n);  // Pyramid (Isosceles triangle)
        // pattern6(n);  // Inverted pyramid
        // pattern7(n);  // Diamond pattern
        // pattern8(n);  // Hollow square
        // pattern9(n);  // Hollow right-angled triangle
        // pattern10(n); // Hollow pyramid
        // pattern11(n); // Hollow diamond
        // pattern12(n); // Butterfly pattern
        // pattern13(n); // Hourglass pattern
        // pattern14(n); // Rhombus pattern
        // pattern15(n); // Hollow rhombus
        
        // ========== NUMBER PATTERNS ==========
        // pattern16(n); // Right-angled triangle with numbers (1 22 333)
        // pattern17(n); // Right-angled triangle with row numbers
        // pattern18(n); // Floyd's triangle
        // pattern19(n); // Pascal's triangle
        // pattern20(n); // Number pyramid
        // pattern21(n); // Reverse number pyramid
        // pattern22(n); // Number diamond
        // pattern23(n); // Continuous number pattern
        // pattern24(n); // Number pattern (1 12 123 1234)
        // pattern25(n); // Palindrome number pyramid
        // pattern26(n); // Binary number triangle
        // pattern27(n); // Increasing number pyramid
        
        // ========== ALPHABET PATTERNS ==========
        // pattern28(n); // Right-angled triangle with same letter
        // pattern29(n); // Right-angled triangle with increasing letters
        // pattern30(n); // Alphabet pyramid
        // pattern31(n); // Alphabet diamond
        // pattern32(n); // Continuous alphabet pattern
        // pattern33(n); // Palindrome alphabet pyramid
        
        // ========== MATRIX TRAVERSAL PATTERNS ==========
        // pattern34(n); // Spiral matrix (clockwise)
        // pattern35(n); // Zigzag pattern
        // pattern36(n); // Diagonal pattern
         pattern37(n); // Snake pattern
        // pattern38(n); // Boundary traversal
        
        // ========== ADVANCED PATTERNS ==========
        // pattern39(n); // Swastik pattern
        // pattern40(n); // Plus pattern
        // pattern41(n); // Cross (X) pattern
        // pattern42(n); // Sandglass pattern
        // pattern43(n); // Hollow hourglass
        // pattern44(n); // Wave pattern
        // pattern45(n); // Triangle with numbers (decreasing)

        // ========== FREQUENTLY ASKED IN ZOHO ==========
        // pattern46(n); // Number square pattern
        // pattern47(n); // Reverse number triangle
        // pattern48(n); // Mirrored number pyramid
        // pattern49(n); // Hollow number square
        // pattern50(n); // Alphabet inverted pyramid
        // pattern51(n); // Number pattern (row * col)
        // pattern52(n); // Left arrow pattern
        // pattern53(n); // Right arrow pattern
        // pattern54(n); // Double arrow pattern
        // pattern55(n); // Crown pattern
        // pattern56(n); // Heart pattern
        // pattern57(n); // Fibonacci triangle
        // pattern58(n); // Prime number triangle
        // pattern59(n); // Composite spiral
        // pattern60(n); // Matrix diagonal sum pattern

    }
    
    // ========== STAR PATTERNS ==========
    
    // Pattern 1: Right-angled triangle
    // *
    // **
    // ***
    // ****
    static void pattern1(int n) {
        // Your code here
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // Pattern 2: Inverted right-angled triangle
    // ****
    // ***
    // **
    // *
    static void pattern2(int n) {
        // Your code here
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n - row + 1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // Pattern 3: Right-aligned triangle
    //    *
    //   **
    //  ***
    // ****
    static void pattern3(int n) {
        // Your code here
        for (int row = 1; row <= n; row++) {
            int totalSpaces = n - row;
            for (int spaces = 1; spaces <= totalSpaces; spaces++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // Pattern 4: Inverted right-aligned triangle
    // ****
    //  ***
    //   **
    //    *
    static void pattern4(int n) {
        // Your code here
        for (int row = 1; row <= n; row++) {
            int totalSpaces = row - 1;
            for (int spaces = 1; spaces <= totalSpaces; spaces++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= n - row + 1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // Pattern 5: Pyramid (Isosceles triangle)
    //    *
    //   ***
    //  *****
    // *******
    static void pattern5(int n) {
        // Your code here
        for (int row = 1; row <= n; row++) {
            int totalSpaces = n - row;
            for (int spaces = 1; spaces <= totalSpaces; spaces++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= 2 * row - 1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }
    
    // Pattern 6: Inverted pyramid
    // *******
    //  *****
    //   ***
    //    *
    static void pattern6(int n) {
        // Your code here
        for (int row = 1; row <= n; row++) {
            int totalSpaces = row - 1;
            for (int spaces = 1; spaces <= totalSpaces; spaces++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= 2 * (n - row + 1) - 1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // Pattern 7: Diamond pattern
    //    *
    //   ***
    //  *****
    // *******
    //  *****
    //   ***
    //    *
    static void pattern7(int n) {
        // Your code here
        for (int row = 1; row <= 2 * n - 1; row++) {
            int totalColsInRow = row > n ? 2 * (2 * n - row + 1) - 3 : 2 * row - 1;
            int totalSpaces = row > n ? row - n : n - row;
            for (int spaces = 1; spaces <= totalSpaces; spaces++) {
                System.out.print(" ");
            }
            for (int col = 1; col <=totalColsInRow; col++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Same as above but as the cleaner formula..
        // Spaces: distanceFromMiddle (simple!)
        // Stars: 2 * (n - distanceFromMiddle) - 1
        for (int row = 1; row <= 2 * n - 1; row++) {
            // Distance from middle row (n)
            int distanceFromMiddle = Math.abs(row - n);

            // Spaces decrease as we approach middle, increase as we move away
            int totalSpaces = distanceFromMiddle;

            // Stars increase as we approach middle, decrease as we move away
            int totalStars = n - distanceFromMiddle + (n - distanceFromMiddle - 1);
            // Simplified: totalStars = 2 * (n - distanceFromMiddle) - 1;

            for (int spaces = 0; spaces < totalSpaces; spaces++) {
                System.out.print(" ");
            }
            for (int col = 0; col < totalStars; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // Pattern 8: Hollow square
    // ****
    // *  *
    // *  *
    // ****
    static void pattern8(int n) {
        // Your code here
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n; col++) {
                if (row == 1 || row == n || col == 1 || col == n){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
    // Pattern 9: Hollow right-angled triangle
    // *
    // **
    // * *
    // ****
    static void pattern9(int n) {
        // Your code here
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                if (row == 1 || row == n || col == 1 || col == row ){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
    // Pattern 10: Hollow pyramid
    //     *
    //    * *
    //   *   *
    //  *******
    static void pattern10(int n) {
        // Your code here
        for (int row = 1; row <= n ; row++) {
            int totalSpaces = n - row;
            for (int spaces = 0; spaces < totalSpaces; spaces++) {
                System.out.print(" ");
            }
            int totalCols = 2 * row - 1;
            for (int col = 1; col <= totalCols; col++) {
                if (row == 1 || row == n || col == 1 || col == totalCols){
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
    // Pattern 11: Hollow diamond
    //    *
    //   * *
    //  *   *
    // *     *
    //  *   *
    //   * *
    //    *
    static void pattern11(int n) {
        // Your code here
        for (int row = 1; row <= 2 * n - 1; row++) {
            int totalSpaces = Math.abs(row - n);
            for (int space = 0; space < totalSpaces; space++) {
                System.out.print(" ");
            }
            int totalCols = row > n ? 2 * (2 * n - row + 1) - 3 : 2 * row - 1;
            for (int col = 1; col <= totalCols; col++) {
                if (row == 1 || col == 1 || col ==totalCols){
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
    // Pattern 12: Butterfly pattern
    // *      *
    // **    **
    // ***  ***
    // ********
    // ***  ***
    // **    **
    // *      *
    static void pattern12(int n) {
        // Your code here
        for (int row = 1; row <= 2 * n - 1; row++) {

            int totalColsInRow = row > n ? 2 * n - row : row;

            for (int firstStars = 0; firstStars < totalColsInRow; firstStars++) {
                System.out.print("*");
            }

            int totalSpaces = 2 * (n - totalColsInRow);

            for (int spaces = 0; spaces < totalSpaces; spaces++) {
                System.out.print(" ");
            }

            for (int secondStars = 1; secondStars <= totalColsInRow; secondStars++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // Pattern 13: Hourglass pattern
    // *******
    //  *****
    //   ***
    //    *
    //   ***
    //  *****
    // *******
    static void pattern13(int n) {
        // Your code here
        for (int row = 1; row <= 2 * n - 1; row++) {
            int totalColInRow = row > n ? 2 * (row - n + 1) - 1 : 2 * (n - row + 1) - 1;

            int totalSpaces = row > n ? 2 * n - row - 1 : row - 1;

            for (int spaces = 1; spaces <= totalSpaces; spaces++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= totalColInRow; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // Pattern 14: Rhombus pattern
    //    ****
    //   ****
    //  ****
    // ****
    static void pattern14(int n) {
        // Your code here
        for (int row = 1; row <= n ; row++) {
            int totalSpaces = n - row;
            for (int spaces = 1; spaces <= totalSpaces ; spaces++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= n ; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // Pattern 15: Hollow rhombus
    //    ****
    //   *  *
    //  *  *
    // ****
    static void pattern15(int n) {
        // Your code here
        for (int row = 1; row <= n ; row++) {
            int totalSpaces = n - row;
            for (int spaces = 1; spaces <= totalSpaces ; spaces++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= n ; col++) {
                if (row == 1 || col == 1 || col == n || row == n){
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
    // ========== NUMBER PATTERNS ==========
    
    // Pattern 16: Right-angled triangle with numbers (repeated)
    // 1
    // 22
    // 333
    // 4444
    static void pattern16(int n) {
        // Your code here
        for (int row = 1; row <= n ; row++) {
            for (int col = 1; col <= row ; col++) {
                System.out.print(row);
            }
            System.out.println();
        }
    }
    
    // Pattern 17: Right-angled triangle with row numbers
    // 1
    // 12
    // 123
    // 1234
    static void pattern17(int n) {
        // Your code here
        for (int row = 1; row <= n ; row++) {
            int temp = 1;
            for (int col = 1; col <= row ; col++) {
                System.out.print(temp);
                temp++;
            }
            System.out.println();
        }
    }
    
    // Pattern 18: Floyd's triangle
    // 1
    // 2 3
    // 4 5 6
    // 7 8 9 10
    static void pattern18(int n) {
        // Your code here
        int counter = 1;
        for (int row = 1; row <= n ; row++) {
            for (int col = 1; col <= row ; col++) {
                System.out.print(counter + " ");
                counter++;
            }
            System.out.println();
        }
    }
    
    // Pattern 19: Pascal's triangle
    // 1
    // 1 1
    // 1 2 1
    // 1 3 3 1
    // 1 4 6 4 1
    static void pattern19(int n) {
        // Your code here
        for (int row = 1; row <= n ; row++) {
            int temp = 1;
            for (int col = 1; col <= row ; col++) {
                System.out.print(temp + " ");
                // Calculate next value using formula: temp = temp * (row - col) / col
                temp = temp * (row - col) / col;
            }
            System.out.println();
        }
    }
    
    // Pattern 20: Number pyramid
    //    1
    //   121
    //  12321
    // 1234321
    static void pattern20(int n) {
        // Your code here
        for (int row = 1; row <= n ; row++) {
            for (int spaces = 1; spaces <= n- row; spaces++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= row; col++) {
                System.out.print(col);
            }
            for (int col = row - 1; col >=1 ; col--) {
                System.out.print(col);
            }
            System.out.println();
        }
    }
    
    // Pattern 21: Reverse number pyramid
    //    1
    //   212
    //  32123
    // 4321234
    static void pattern21(int n) {
        // Your code here
        for (int row = 1; row <= n ; row++) {
            for (int spaces = 1; spaces <= n- row; spaces++) {
                System.out.print(" ");
            }
            for (int col = row ; col > 1 ; col--) {
                System.out.print(col);
            }
            for (int col = 1; col <= row; col++) {
                System.out.print(col);
            }
            System.out.println();
        }
    }
    
    // Pattern 22: Number diamond
    //    1
    //   121
    //  12321
    // 1234321
    //  12321
    //   121
    //    1
    static void pattern22(int n) {
        // Your code here
        for (int row = 1; row <= 2 * n - 1; row++) {
//            int totalColsInRow = row > n ? 2 * (2 * n - row + 1) - 3 : 2 * row - 1;
            int totalSpaces = row > n ? row - n : n - row;
            for (int spaces = 1; spaces <= totalSpaces; spaces++) {
                System.out.print(" ");
            }
            if (row <= n) {
                for (int col = 1; col <= row; col++) {
                    System.out.print(col);
                }
                for (int col = row - 1; col >= 1; col--) {
                    System.out.print(col);
                }
                System.out.println();
            } else {
                for (int col = 1; col < 2 * n - row ; col++) {
                    System.out.print(col);
                }
                for (int col = 2 * n - row ; col >= 1; col--) {
                    System.out.print(col);
                }
                System.out.println();
            }
        }
    }
    
    // Pattern 23: Continuous number pattern
    // 1
    // 23
    // 456
    // 78910
    static void pattern23(int n) {
        // Your code here
        int counter = 1;
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row ; col++) {
                System.out.print(counter);
                counter++;
            }
            System.out.println();
        }
    }
    
    // Pattern 24: Number pattern (incremental per row)
    // 1
    // 12
    // 123
    // 1234
    static void pattern24(int n) {
        // Your code here
        for (int row = 1; row <= n; row++) {
            int temp = 1;
            for (int col = 1; col <= row ; col++) {
                System.out.print(temp);
                temp++;
            }
            System.out.println();
        }
    }
    
    // Pattern 25: Palindrome number pyramid
    //       1
    //     1 2 1
    //   1 2 3 2 1
    // 1 2 3 4 3 2 1
    static void pattern25(int n) {
        // Your code here
    }
    
    // Pattern 26: Binary number triangle
    // 1
    // 01
    // 101
    // 0101
    static void pattern26(int n) {
        // Your code here
    }
    
    // Pattern 27: Increasing number pyramid
    //    1
    //   222
    //  33333
    // 4444444
    static void pattern27(int n) {
        // Your code here
    }
    
    // ========== ALPHABET PATTERNS ==========
    
    // Pattern 28: Right-angled triangle with same letter
    // A
    // BB
    // CCC
    // DDDD
    static void pattern28(int n) {
        // Your code here
    }
    
    // Pattern 29: Right-angled triangle with increasing letters
    // A
    // AB
    // ABC
    // ABCD
    static void pattern29(int n) {
        // Your code here
    }
    
    // Pattern 30: Alphabet pyramid
    //    A
    //   ABA
    //  ABCBA
    // ABCDCBA
    static void pattern30(int n) {
        // Your code here
    }
    
    // Pattern 31: Alphabet diamond
    //    A
    //   ABA
    //  ABCBA
    // ABCDCBA
    //  ABCBA
    //   ABA
    //    A
    static void pattern31(int n) {
        // Your code here
    }
    
    // Pattern 32: Continuous alphabet pattern
    // A
    // BC
    // DEF
    // GHIJ
    static void pattern32(int n) {
        // Your code here
    }
    
    // Pattern 33: Palindrome alphabet pyramid
    //       A
    //     A B A
    //   A B C B A
    // A B C D C B A
    static void pattern33(int n) {
        // Your code here
    }
    
    // ========== MATRIX TRAVERSAL PATTERNS ==========
    
    // Pattern 34: Spiral matrix (clockwise)
    // Create and print n x n matrix in spiral order
    // Example for n=4:
    // 1  2  3  4
    // 12 13 14 5
    // 11 16 15 6
    // 10 9  8  7
    static void pattern34(int n) {
        // Your code here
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
    
    // Pattern 35: Zigzag pattern
    // Print n x n matrix in zigzag order
    // Example for n=4:
    // 1  2  3  4
    // 8  7  6  5
    // 9  10 11 12
    // 16 15 14 13
    static void pattern35(int n) {
        // Your code here
    }
    
    // Pattern 36: Diagonal pattern
    // Print matrix diagonally
    // Example for n=4:
    // 1  2  4  7
    // 3  5  8  11
    // 6  9  12 14
    // 10 13 15 16
    static void pattern36(int n) {
        // Your code here
    }
    
    // Pattern 37: Snake pattern
    // Print in snake pattern (right, down, left, down...)
    // Example for n=3:
    // 1 2 3
    // 6 5 4
    // 7 8 9
    static void pattern37(int n) {
        // Your code here
        int[][] matrix = new int[n][n];

        int counter = 1;
        for (int row = 0; row < n; row++) {
            if (row % 2 == 0){
                // Even rows: fill left to right
                for (int col = 0; col < n; col++) {
                    matrix[row][col] = counter++;
                }
            }else {
                for (int col = n - 1; col >= 0 ; col--) {
                    matrix[row][col] = counter++;
                }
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
    
    // Pattern 38: Boundary traversal
    // Print only the boundary elements of n x n matrix
    // Example for n=4:
    // 1  2  3  4
    // 12       5
    // 11       6
    // 10 9  8  7
    static void pattern38(int n) {
        // Your code here
    }
    
    // ========== ADVANCED PATTERNS ==========
    
    // Pattern 39: Swastik pattern
    // Print swastik for odd n
    static void pattern39(int n) {
        // Your code here
    }
    
    // Pattern 40: Plus pattern
    // Print plus (+) sign
    //   *
    //   *
    // *****
    //   *
    //   *
    static void pattern40(int n) {
        // Your code here
    }
    
    // Pattern 41: Cross (X) pattern
    // Print X pattern
    // *   *
    //  * *
    //   *
    //  * *
    // *   *
    static void pattern41(int n) {
        // Your code here
    }
    
    // Pattern 42: Sandglass pattern
    // *****
    //  ***
    //   *
    //  ***
    // *****
    static void pattern42(int n) {
        // Your code here
    }
    
    // Pattern 43: Hollow hourglass
    // *****
    //  * *
    //   *
    //  * *
    // *****
    static void pattern43(int n) {
        // Your code here
    }
    
    // Pattern 44: Wave pattern
    // Create wave-like pattern
    static void pattern44(int n) {
        // Your code here
    }
    
    // Pattern 45: Triangle with numbers (decreasing)
    // 1234
    // 123
    // 12
    // 1
    static void pattern45(int n) {
        // Your code here
    }

    // ========== FREQUENTLY ASKED IN ZOHO ==========

    // Pattern 46: Number square pattern
    // 1 1 1 1
    // 2 2 2 2
    // 3 3 3 3
    // 4 4 4 4
    static void pattern46(int n) {
        // Your code here
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n ; col++) {
                System.out.print(row+" ");
            }
            System.out.println();
        }
    }

    // Pattern 47: Reverse number triangle
    // 4 4 4 4
    // 3 3 3
    // 2 2
    // 1
    static void pattern47(int n) {
        // Your code here`
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n - row + 1 ; col++) {
                System.out.print(n - row + 1 + " ");
            }
            System.out.println();
        }
    }

    // Pattern 48: Mirrored number pyramid
    //    1
    //   1 2
    //  1 2 3
    // 1 2 3 4
    static void pattern48(int n) {
        // Your code here
        for (int row = 1; row <= n; row++) {
            int temp = 1;
            for (int spaces = 0; spaces < n - row; spaces++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= row ; col++) {
                System.out.print(temp+" ");
                temp++;
            }
            System.out.println();
        }
    }

    // Pattern 49: Hollow number square
    // 1 2 3 4
    // 1     4
    // 1     4
    // 1 2 3 4
    static void pattern49(int n) {
        // Your code here
        for (int row = 1; row <= n; row++) {

            for (int col = 1; col <= n ; col++) {
                if (row == 1 || row == n || col == 1 || col == n){
                    System.out.print(col+" ");
                }
                else
                    System.out.print("  "); // 2 spaces for row and column..
            }
            System.out.println();
        }
    }

    // Pattern 50: Alphabet inverted pyramid
    // ABCD
    // ABC
    // AB
    // A
    static void pattern50(int n) {
        // Your code here
        for (int row = 1; row <= n; row++) {
            char ch = 'A';
            for (int col = 1; col <= n - row + 1 ; col++) {
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }

    // Pattern 51: Number pattern (row * col)
    // 1  2  3  4
    // 2  4  6  8
    // 3  6  9  12
    // 4  8  12 16
    static void pattern51(int n) {
        // Your code here
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n ; col++) {
                System.out.print(row * col +" ");
            }
            System.out.println();
        }
    }

    // Pattern 52: Left arrow pattern
    //     *
    //    **
    //   ***
    //  ****
    // *****
    //  ****
    //   ***
    //    **
    //     *
    static void pattern52(int n) {
        // Your code here
        for (int row = 1; row <= 2 * n - 1; row++) {
          //  int totalSpaces = row > n ? row - n : n - row;
            int totalSpaces = Math.abs(row - n);
            for (int spaces = 0; spaces < totalSpaces; spaces++) {
                System.out.print(" ");
            }
            int totalCols = row > n ? 2 * n - row : row;
            for (int col = 1; col <= totalCols ; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Pattern 53: Right arrow pattern
    // *
    // **
    // ***
    // ****
    // *****
    // ****
    // ***
    // **
    // *
    static void pattern53(int n) {
        // Your code here
        for (int row = 1; row <= 2 * n - 1; row++) {
            int totalCols = row > n ? 2 * n - row : row;
            for (int col = 1; col <= totalCols ; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Pattern 54: Double arrow pattern (combination of left and right)
    //     *         *
    //    **        **
    //   ***       ***
    //  ****      ****
    // *****     *****
    //  ****      ****
    //   ***       ***
    //    **        **
    //     *         *
    static void pattern54(int n) {
        // Your code here
    }

    // Pattern 55: Crown pattern
    // *     *     *
    // **   ***   **
    // *** ***** ***
    // *************
    static void pattern55(int n) {
        // Your code here
    }

    // Pattern 56: Heart pattern
    // Draw a heart shape using stars
    static void pattern56(int n) {
        // Your code here
    }

    // Pattern 57: Fibonacci triangle
    // 1
    // 1 1
    // 1 1 2
    // 1 1 2 3
    // 1 1 2 3 5
    static void pattern57(int n) {
        // Your code here
    }

    // Pattern 58: Prime number triangle
    // 2
    // 3 5
    // 7 11 13
    // 17 19 23 29
    static void pattern58(int n) {
        // Your code here
    }

    // Pattern 59: Composite spiral (spiral with 2D array logic)
    // Advanced: Fill matrix spirally then print
    static void pattern59(int n) {
        // Your code here
    }

    // Pattern 60: Matrix diagonal sum pattern
    // Print matrix where diagonal elements are sum of row+col
    // Example n=4:
    // 0 1 2 3
    // 1 2 3 4
    // 2 3 4 5
    // 3 4 5 6
    static void pattern60(int n) {
        // Your code here
    }
}