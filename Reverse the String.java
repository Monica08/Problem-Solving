 Reverse the String

Fill in the blanks with code so that the program accepts a string and reverses the string using StringBuilder.
Then the program must print the reversed string as the output.

Example Input/Output 1:
Input:
skillrack

Output:
kcarlliks

Example Input/Output 2:
Input:
programming

Output:
gnimmargorp


import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.reverse();
        
        System.out.print(sb.toString());
    }
}
