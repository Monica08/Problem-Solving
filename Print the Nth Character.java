Print the Nth Character

Fill in the blanks with code so that the program accepts a string and an integer N, 
then prints the Nth character of the string.

Example Input/Output 1:
Input:
Computer
3

Output:
m

Max Execution Time Limit: 500 millisecs



import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        
        int N = sc.nextInt();
        System.out.print(str.charAt(N - 1));
    }
}
