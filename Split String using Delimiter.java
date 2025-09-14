

Fill in the blanks with code so that the program accepts a string and splits the string using a 
delimiter ':'. Then the program must print the values in the string array obtained by splitting 
the string as the output.

Example Input/Output 1:
Input:
one:two:three:four

Output:
one
two
three
four


import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();  // read the full input line

        // split string using ":" delimiter
        String[] strArr = str.split(":");

        // print each part
        for (String val : strArr) {
            System.out.println(val);
        }
    }
}
