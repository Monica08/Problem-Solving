Print from Xth to Yth Character

Fill in the blanks with code so that the program accepts a string and prints the characters from 
Xth to Yth position as the output.

Example Input/Output 1:
Input:
Network
3 6

Output:
twor


import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        
        int X = sc.nextInt();
        int Y = sc.nextInt();
        
        System.out.print(str.substring(X - 1, Y));
    }
}
