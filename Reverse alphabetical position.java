Write a program to accept a lowercase alphabet and print its reverse alphabetical position.

The reverse alphabetical position is defined as:
a → 26
b → 25
c → 24
…
z → 1

Input Format:
The first line contains a single lowercase alphabet.

Output Format:
Print the reverse position of the given alphabet.

Constraints:
The input character will always be a lowercase English alphabet.

Sample Input 1:
b

Sample Output 1:
25

Sample Input 2:
z

Sample Output 2:
1




import java.util.Scanner;

public class Hello {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);

        System.out.print(26 - (ch - 'a'));
    }
}
