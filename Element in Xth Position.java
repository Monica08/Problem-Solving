Element in Xth Position

The program must accept N integers and an integer X as the input. The program must print the Xth integer as the output.

Boundary Condition(s):
1 <= N <= 100
1 <= X <= N

Example Input/Output 1:
Input:
5
10 52 63 74 90
3

Output:
63

Example Input/Output 2:
Input:
7
10 56 74 85 94 23 14
7

Output:
14

import java.util.*;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int index = 0; index < N; index++) {
            arr[index] = sc.nextInt();
        }
        int X = sc.nextInt();
        System.out.print(arr[X - 1]);
    }
}
