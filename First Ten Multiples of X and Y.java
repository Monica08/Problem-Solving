First Ten Multiples of X and Y

The program must accept two integers X and Y as the input. The program must print the first 10 multiples of X and Y as the output.

Example Input/Output 1:
Input:
3 7

Output:
3 6 7 9 12 14 15 18 21 24

Example Input/Output 2:
Input:
8 7

Output:
7 8 14 16 21 24 28 32 35 40



import java.util.*;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int X = sc.nextInt();
        int Y = sc.nextInt();
        int printCtr = 1, val = 1;
        while (printCtr <= 10) {
            if (val % X == 0 || val % Y == 0) {
                System.out.print(val + " ");
                printCtr++;
            }
            val++;
        }
    }
}
	