Fill in the blanks with code so that the program accepts a string and prints the last three characters in the string.

Example Input/Output 1:
Input:
SkillRack

Output:
ack

Example Input/Output 2:
Input:
Programming

Output:
ing

import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(str.substring(str.length() - 3));
    }
}
