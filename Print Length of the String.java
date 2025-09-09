Print Length of the String

Fill in the blanks with code so that the program accepts a string and prints the length of the string as the output.

Example Input/Output 1:
Input:
apple
Output:
5

Example Input/Output 2:
Input:
network

Output:
7

import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.print(str.length());
    }
}
