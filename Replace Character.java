
MFIB - Replace Character

Fill in the blanks with code so that the program accepts a string str and two characters ch1 and ch2 as the input. 
Then the program must replace all the occurrences of ch1 in str by ch2. 
Finally, the program prints the modified string as the output.

Example Input/Output 1:
Input:
robotics
o e

Output:
rebetics

Example Input/Output 2:
Input:
EtherNet
N n

Output:
Ethernet


import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        
        char ch1 = sc.next().charAt(0);
        char ch2 = sc.next().charAt(0);
        
        System.out.print(str.replace(ch1, ch2));
    }
}
