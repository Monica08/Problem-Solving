Count of Uppercase Characters in a String

Write a Java program to read a string S and print the number of uppercase letters present in it.

Input Format:
The first line contains the string S.

Output Format:
Print the count of uppercase characters in the given string.

Example Input:
HeLLoWorld

Example Output:
5

import java.util.Scanner;

public class CountUppercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String S = sc.nextLine();
        int count = 0;
        for (int i = 0; i < S.length(); i++) {
            if (Character.isUpperCase(S.charAt(i)))
                count++;
        }
        System.out.println(count);
    }
}
