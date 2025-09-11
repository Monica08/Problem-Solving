 Print the String N Times

Fill in the blanks with code so that the program accepts a string and prints the string N times repeatedly as the output.

Example Input/Output 1:
Input:
Lion
5

Output:
LionLionLionLionLion


import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int N = sc.nextInt();

        System.out.print(str.repeat(N));
    }
}
