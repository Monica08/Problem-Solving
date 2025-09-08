Print Digits - X and Y

The program must accept two integers X and Y as the input. The program must print all the digits from the unit digit of X to the unit digit of Y as the output.

Example Input/Output 1:
Input:
512 69
Output:
2 3 4 5 6 7 8 9

Example Input/Output 2:
Input:
37 44
Output:
7 6 5 4


import java.util.*;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int X = sc.nextInt();
        int Y = sc.nextInt();

        int start = X % 10;  // unit digit of X
        int end = Y % 10;    // unit digit of Y

        if (start <= end) {
            for (int i = start; i <= end; i++) {
                System.out.print(i + " ");
            }
        } else {
            for (int i = start; i >= end; i--) {
                System.out.print(i + " ");
            }
        }
    }
}
