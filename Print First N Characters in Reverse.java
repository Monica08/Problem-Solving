
Print First N Characters in Reverse

Fill in the blanks with code so that the program must accept a string str and an integer N as the input.
The program must print the first N characters in the string str in the reverse order.

Note: The value of N is always less than or equal to the length of the string.

Example Input/Output 1:
Input:

apple
3


Output:

ppa



import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        
        int N = sc.nextInt();
        
        StringBuilder sb = new StringBuilder(str.substring(0, N));
        
        System.out.print(sb.reverse().toString());
    }
}
