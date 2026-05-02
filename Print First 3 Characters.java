Print First 3 Characters

fill in the blanks with code so that the program accepts a string and prints the first three haracters as the output.

Note: The length of the string is always greater than or equal to three.

Example Input/Output 1:

Input:

programmer

Output: pro





import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        System.out.print(str.substring(0, 3));
    }
}
