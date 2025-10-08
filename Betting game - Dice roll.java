Betting game - Dice roll

In a betting game involving the roll of a dice, Sandeep gains Rs.X if an odd number turns up
and he loses Rs.Y if an even number turns up. The numbers shown on the face of the dice in a
certain number of games is passed as input. The values of X and Y are also passed as input.
The program must print the net gain or loss as the output.

Input Format:
The first line will contain the numbers shown on the face of the dice separated by one or more spaces.
The second line will contain the value of X.
The third line will contain the value of Y.

Output Format:
The net gain or loss (loss will be a negative value).

Sample Input/Output:

Example 1:
Input:
1 4 3
10
30

Output:
-10

Explanation:
He gains 20 rupees for 1 and 3 and loses 30 rupees for 4.
Hence, there is a net loss of 20 - 30 = -10.

Example 2:
Input:
2 5 3 1 6 4
10
10

Output:
0


import java.util.*;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] a = sc.nextLine().split("\\s+");
        int X = sc.nextInt(), Y = sc.nextInt(), total = 0;
       

        for (String s : a) {
            int n = Integer.parseInt(s);
            if (n % 2 != 0)
                total += X;
            else
                total -= Y;
        }

        System.out.print(total);
    }
}
