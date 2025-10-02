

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


// we can use like this also as in 44 line 
import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();  // read first number
        sc.next();             // read and ignore the ":" delimiter
        int B = sc.nextInt();  // read second number

        System.out.println(A + B);

        sc.close();
    }
}


