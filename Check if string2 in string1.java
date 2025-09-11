Check if string2 in string1

Fill in the blank with code so that the program accepts two string values and prints Yes or No
based on if string2 is present in string1.

Example Input/Output 1:
Input:
environment
ment
Output:
Yes

Example Input/Output 2:
Input:
happy
apple
Output:
No


import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();   // first input string
        String str2 = sc.nextLine();   // second input string

        if (str1.contains(str2)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}

