 Previous Alphabet

Please fill in the blanks with code so that the program accepts an alphabet CH and prints the previous alphabet of CH.
Note: The value of CH cannot be a or A.


import java.util.Scanner;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);   // read a single character

        System.out.print((char)(ch - 1));  // print previous alphabet
    }
}
