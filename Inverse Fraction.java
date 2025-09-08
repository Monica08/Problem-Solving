Inverse Fraction

The program must accept a fraction X/Y as the input. The program must invert the fraction and print the result with the precision up to two decimal places as the output.

Example Input/Output 1:
Input:
3/5
Output:
1.67
Explanation:
3/5 is inverted as 5/3. So the result is 1.67 (with the precision up to 2 decimal places)

Example Input/Output 2:
Input:
5/3
Output:
0.60


import java.util.Scanner;

public class InverseFraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Read fraction as string (example: "3/5")
        String input = sc.nextLine();
        
        // Split numerator and denominator
        String[] parts = input.split("/");
        int X = Integer.parseInt(parts[0]);
        int Y = Integer.parseInt(parts[1]);
        
        // Invert the fraction: Y / X
        double result = (double) Y / X;
        
        // Print with 2 decimal places
        System.out.printf("%.2f", result);
    }
}
