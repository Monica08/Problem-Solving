 Four Integers - Product of Quotient and Remainder

Fill in the blanks with code so that the program accepts four integers as the input. 
The program gets the quotient Q when the second integer is divided by the third integer. 
Then the program gets the remainder R when the first integer is divided by the fourth integer. 
Finally, the program must print the product of Q and R as the output.


import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int C = sc.nextInt();
        int A = sc.nextInt();
        int B = sc.nextInt();
        int D = sc.nextInt();

        int Q = A / B;
        int R = C % D;

        System.out.print(Q * R);
    }
}
