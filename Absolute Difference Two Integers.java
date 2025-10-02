Absolute Difference Two Integers

Write a Java program to find the absolute difference between two integers.


//The absolute difference between two numbers a and b is simply:

//Math.abs(a - b)  


In Java, we can use Math.abs() to get the absolute value.
import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int diff = Math.abs(a - b);   // absolute difference

        System.out.println(diff);

        sc.close();
    }
}
