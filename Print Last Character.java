 Print Last Character

Fill in the blanks with code so that the program accepts a string and prints the last character in it as the output.



import java.util.Scanner;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.print(str.charAt(str.length() - 1));
    }
}
