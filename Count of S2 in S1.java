Count of S2 in S1

The program must accept two string values S1 and S2 as the input where the length of S2 is always 2. The program print the number of occurrences of the string S2 in S1 as the output.

Boundary Condition(s):
2 <= Length of S1 <= 100

Example Input/Output 1:
Input:
tomato
to
Output:
2

Example Input/Output 2:
Input:
AABBBCCBB
BB
Output:
3

import java.util.*;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        
        int count = 0;
        for (int i = 0; i <= s1.length() - 2; i++) {
            if (s1.substring(i, i + 2).equals(s2)) {
                count++;
            }
        }
        
        System.out.println(count);
    }
}
