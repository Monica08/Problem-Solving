N Pattern

The program must accept an odd integer N and a character CH as the input. 
The program must print the desired pattern as shown in the Example Input/Output section.

Boundary Condition(s):
3 <= N <= 49

Example Input/Output 1:
Input:
5 *

Output:
*---*
**--*
*-*-*
*--**
*---*

Example Input/Output 2:
Input:
7 @

Output:
@-----@
@@----@
@-@---@
@--@--@
@---@-@
@----@@
@-----@
"""



import java.util.*;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        char ch = sc.next().charAt(0);
        for (int row = 1; row <= N; row++) {
            for (int col = 1; col <= N; col++) {
                if (row == col || col == 1 || col == N) {
                    System.out.print(ch);
                } else {
                    System.out.print("-");
                }
            }
            System.out.println("\n");
        }
    }
}

