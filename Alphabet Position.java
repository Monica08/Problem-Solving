Alphabet Position

Fill in the blank with code so that the program accepts an alphabet and prints the position of the alphabet.

Example Input/Output 1:
Input:
a
Output:
1

Example Input/Output 2:
Input:
y
Output:
25

Max Execution Time Limit: 500 milliseconds
"""

# Save it into a text file
file_path = "/mnt/data/Alphabet_Position_Question.txt"

with open(file_path, "w") as f:
    f.write(question_text)

file_path


import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        ch = Character.toLowerCase(ch);
        System.out.print((ch - 'a') + 1);
    }
}

//explain

ch = 'a' → 97
'a' = 97
ch - 'a' = 97 - 97 = 0

ch = 'y' → 121
'a' = 97
ch - 'a' = 121 - 97 = 24
