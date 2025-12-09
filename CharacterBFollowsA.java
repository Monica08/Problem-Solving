Character B follows A

Given a string S and two characters A, B the program must print the
number of occurrences where A is followed by B.

Boundary Conditions: Length of the string S is between 2 and 200.

Input Format: First line will contain the string value S. Second line
will contain the value of A. Third line will contain the value of B.

Output Format: First line will contain the integer which represents the
number of occurrences in string S where A is followed by B.

Sample Input/Output:

Example 1: Input: malayalam a l

Output: 2

Explanation: The two occurrences where a is followed by l is
highlighted.

Example 2: Input: engine e n

Output: 1


import java.util.*;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String S = sc.nextLine();
        char A = sc.nextLine().charAt(0);
        char B = sc.nextLine().charAt(0);

        int count = 0;

        for (int i = 0; i < S.length() - 1; i++) {
            if (S.charAt(i) == A && S.charAt(i + 1) == B) {
                count++;
            }
        }

        System.out.println(count);
    }
}
