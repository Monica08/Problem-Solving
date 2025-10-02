 Four Integers - Quotient - Subtraction and Sum

Fill in the blanks with code so that the program must accept four integers and find the sum of the second and the third integer as S. Then the program must find the difference when the fourth integer is subtracted from the first integer as D. Finally, the program must print the quotient when D divided by S as the output.



import java.util.Scanner;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int C = sc.nextInt();
        int A = sc.nextInt();
        int B = sc.nextInt();
        int D = sc.nextInt();

        System.out.printf("%d", (A + B) / (C - D));
    }
}
