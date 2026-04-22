Problem: HCF/GCD of Two Numbers

The program must accept two numbers **X** and **Y** and then print their **HCF (Highest Common Factor) / GCD (Greatest Common Divisor)Input Format:

 The first line denotes the value of X
 The second line denotes the value of Y
Output Format:

 The first line contains the HCF of X and Y

---

Boundary Conditions:

1 ≤ X ≤ 999999
1 ≤ Y ≤ 999999

---

Example Input/Output 1:

Input:
30
40

Output:
10

---
Example Input/Output 2:

Input:
15
10

Output:
5



import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();

        // Euclidean Algorithm
        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }

        System.out.println(x);
    }
}



or


import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();
        int gcd = 1;

        for (int i = 1; i <= Math.min(x, y); i++) {
            if (x % i == 0 && y % i == 0) {
                gcd = i;
            }
        }

        System.out.println(gcd);
    }
}
