MFIB-Check String starts with pan

Fill in the blanks with code so that the program must accept a string str as the input. The program must print YES if the string starts with pan. Else the program must print NO as the output.

Example Input/Output 1:

Input:

panic

Output: YES

Example Input/Output 2: Input

japan

Output: NO



import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        if(str.startsWith("pan")) {
            System.out.print("YES");
        } else {
            System.out.print("NO");
        }
    }
}
