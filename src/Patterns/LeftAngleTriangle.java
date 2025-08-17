package Patterns;

public class LeftAngleTriangle {
    public static void main(String[] args) {
        leftAngleTriangle(5);
    }

    /**
    left angle triangle with numbers,from top to bottom consecutively...
     **/
    private static void leftAngleTriangle(int n) {
        for (int i = 1; i <= n; i++) {
            int temp = i;
            for (int j = 1; j <= i; j++) {
                System.out.print(temp+" ");
                temp +=n-j;
            }
            System.out.println();
        }
    }
}
