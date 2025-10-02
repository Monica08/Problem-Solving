 Tenth Digit Odd (Condition)

Fill in the blank with code so that the program accepts an integer and prints "yes" if the tenth digit is odd. Else the program must print "no".



import java.util.Scanner;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if (((num / 10) % 10) % 2 != 0) {
            System.out.print("yes");
        } else {
            System.out.print("no");
        }
    }
}
