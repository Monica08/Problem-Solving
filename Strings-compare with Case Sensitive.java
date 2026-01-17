Strings-compare with Case Sensitive

Write a Java program to check whether two strings are equal using a string comparison method that is case-sensitive.(extractly matches s1 and s2)

INPUT FORMAT:
The first line contains the first string.
The second line contains the second string.

OUTPUT FORMAT:


SAMPLE INPUT:
Hello
Hello

SAMPLE OUTPUT:
Equal


import java.util.Scanner;

public class Hello {
public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    String s1 = sc.nextLine();
    String s2 = sc.nextLine();

    if (s1.equals(s2)) {
        System.out.print("Equal");
    } else {
        System.out.print("Not Equal");
    }
}
}