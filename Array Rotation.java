Problem Statement:
You are given an array of n integers and a non-negative
integer k. Rotate the array to the
left by k positions. In one left
rotation, the first element moves
to the end and every other
element shifts one place towards the front. Print the array after all k rotations.

Left rotation
import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int k = sc.nextInt();
        k = k % n;

        for (int i = 0; i < k; i++) {
            int x = a[0];

            for (int j = 0; j < n - 1; j++) {
                a[j] = a[j + 1];
            }

            a[n - 1] = x;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}


right rotation

import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int k = sc.nextInt();
        k = k % n;

        for (int i = 0; i < k; i++) {
            int x = a[n - 1];

            for (int j = n - 1; j > 0; j--) {
                a[j] = a[j - 1];
            }

            a[0] = x;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}	

output

5
10 20 30 40 50
2
40 50 10 20 30


int x = a[n - 1];


Stores the last element in x.
for (int j = n - 1; j > 0; j--) {
    a[j] = a[j - 1];
}


Moves every element one position to the right.
a[0] = x;


Places the previously stored last element at the beginning.

Left vs Right rotation in Java
Left rotation	Right rotation
Store a[0]	Store a[n-1]
Shift elements left	Shift elements right
a[n-1] = x	a[0] = x
Remember:
- Left rotation → First element goes to the last.
- Right rotation → Last element goes to the first.