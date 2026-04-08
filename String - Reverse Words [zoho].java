String - Reverse Words [zoho]

A string S is passed as the input. The program must reverse the order of the words in the string and print them as the output.

Input Format:

The first line will contain S.

Output Format:

The first line will contain the words in the string S in the reverse order.

Boundary Conditions: Length of S is from 5 to 100.

Example Input/Output 1: Input: Today is Friday

Output: Friday is Today

Example Input/Output 2: Input: five six ten eleven

Output:

eleven ten six five




import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read full line
        String s = sc.nextLine();

        // Split into words
        String[] words = s.split("\\s+"); // split as { "today" "is" "Friday"}

        // Print in reverse order
        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i]);
            if (i != 0) {     // a[2] = Friday ; a[1] = is; a[0] = today -> after today there is no need of spaces because it is last word 
                System.out.print(" ");
            }
        }
    }
}
