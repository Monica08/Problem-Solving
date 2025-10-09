	

Print Odd Numbers Between Two Integers (Excluding the First Number)

Write a Java program to read two integers X and Y, and print all odd numbers between X and Y, excluding X itself.

Input Format:
The first line contains two integers X and Y separated by space.

Output Format:
Print all odd numbers between X and Y (excluding X), separated by a space.

Example Input:
3 10

Example Output:
5 7 9


import java.util.Scanner;

public class OddNumbersBetween {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int X = sc.nextInt();
        int Y = sc.nextInt();
        for (int i = X + 1; i <= Y - 1; i++) {   // start from next number
            if (i % 2 != 0)
                System.out.print(i + " ");
        }
    }
}
