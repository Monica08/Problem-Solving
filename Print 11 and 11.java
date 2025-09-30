 Print 11 and 11

Initialize the value of N so that the program prints 11 and 11 separated by a space.



public class Hello {
    public static void main(String[] args) {
        int N = 10;
        System.out.printf("%d %d", ++N, N++);
    }
}


//explanation

🔹 Pre-increment (++N)

The variable is increased first, then the updated value is used in the expression.

Example:

int N = 5;
System.out.println(++N);


Steps:

++N → increase first → N = 6

Then print → 6

🔹 Post-increment (N++)

The current value is used first, then the variable is increased afterward.

Example:

int N = 5;
System.out.println(N++);


Steps:

Use current value → print 5

Then increase → N = 6 (after statement ends)