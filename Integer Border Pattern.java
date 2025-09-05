Integer Border Pattern

The program must accept an integer N as the input. The program must print the desired
pattern as shown in the Example Input/Output section.

Boundary Condition(s):
3 <= N <= 100

Example Input/Output 1:
Input:
5

Output:
1 2 3 4 5
6 * * * 7
8 * * * 9
10 * * * 11
12 13 14 15 16

Example Input/Output 2:
Input:
4

Output:
1 2 3 4
5 * * 6
7 * * 8
9 10 11 12



import java.util.*;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int printVal = 1;
        for (int row = 1; row <= N; row++) {
            for (int col = 1; col <= N; col++) {
                if (row == 1 || row == N || col == 1 || col == N) {
                    System.out.print(printVal++ + " ");
                } else {
                    System.out.print("* ");
                }
            }
            System.out.println("\n");
        }
    }
}
