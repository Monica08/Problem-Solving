Special Characters - Pattern

The program must accept an integer N as the input. The program must print the desired 
pattern as shown in the Example Input/Output section.

Boundary Condition(s):
2 <= N <= 100

Example Input/Output 1:
Input:
5

Output:
#----
*#---
**#--
***#-
****#

Example Input/Output 2:
Input:
4

Output:
#---
*#--
**#-
***#



import java.util.*;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for (int ctr = 1; ctr <= N; ctr++) {
            for (int asteriskCtr = 1; asteriskCtr <= ctr - 1; asteriskCtr++)
                System.out.print("*");
            System.out.print("#");
            for (int hyphenCtr = 1; hyphenCtr <= N - ctr; hyphenCtr++)
                System.out.print("-");
            System.out.print("\n");
        }
    }
}
