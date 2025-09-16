Perimeter of a rectangle

The length L and breadth B of a rectangle are passed as input. 
The program must calculate the perimeter of the rectangle and 
print the perimeter as the output. Both L and B are positive integers.

Input Format:
The first line denotes the length L.
The second line denotes the breadth B.

Example Input/Output:
Input:
20
10

Output:
60


import java.util.*;

public class Perimeter_of_the_rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int length = sc.nextInt();
        int breadth = sc.nextInt();
        int perimeter = 2 * (length + breadth);
        System.out.println(perimeter);
    }
}
