Reverse Odd Digits

The program must accept an integer N as the input. The program must print all the odd digits of N in reverse order as the output. If there is no odd digit in N then the program must print -1 as the output.

Example Input/Output 1:
Input:
1047655

Output:
5571

Example Input/Output 2:
Input:
24820

Output:
-1


import java.util.*;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        boolean printed = false;
        while (N > 0) {
            if (N % 2 != 0) {
                System.out.print(N % 10);
                printed = true;
            }
            N /= 10;
        }
        if (!printed) {
            System.out.print("-1");
        }
    }
}
