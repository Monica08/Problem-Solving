 Convert String to char Array

Fill in the blanks with code so that the program accepts a string and converts the string into a character array. Then the program must print each character in the character array as the output.

Example Input/Output 1:
Input:
skillrack

Output:
s k i l l r a c k


import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();   // Input string

        char[] charArr = str.toCharArray();  // Convert to char array

        for (char ch : charArr) {  // for-each loop
            System.out.print(ch + " ");  // Print using 'ch'
        }
    }
}
