Reverse Even Integers

The program must accept N integers as the input. The program must print all the even integers among the N integers in reverse order as the output. If there is no even integer then the program must print -1 as the output.

Boundary Condition(s):
1 <= N <= 100
1 <= Each integer value <= 10^5

Example Input/Output 1:
Input:
5
1 2 5 7 8
Output:
8 2

Example Input/Output 2:
Input:
4
1 3 5 7
Output:
-1

Hints:
n = int(input().strip())
arr = list(map(int, input().split()))

evens = [x for x in arr if x % 2 == 0]

if evens:
    print(*evens[::-1])
else:
    print(-1)



import java.util.*;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        boolean printed = false;
        for (int index = 0; index < N; index++) {
            arr[index] = sc.nextInt();
        }
        for (int index = N - 1; index >= 0; index--) {
            if (arr[index] % 2 == 0) {
                System.out.print(arr[index] + " ");
                printed = true;
            }
        }
        if (!printed) {
            System.out.print("-1");
        }
    }
}

