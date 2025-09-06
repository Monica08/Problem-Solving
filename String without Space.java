 String without Space

# The program must accept a string S with space as the input.
# The program must print the string without any space as the output.

# Boundary Condition(s):
# 1 <= Length of S <= 100

# Example Input/Output 1:
# Input:
# Hi this is skillrack
# Output:
# Hithisisskillrack

# Example Input/Output 2:
# Input:
# Incredible India is my country
# Output:
# IncredibleIndiaismycountry

# Python Implementation

s = input().strip()
print(s.replace(" ", ""));


import java.util.*;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.print(str.replace(" ", ""));
    }
}
