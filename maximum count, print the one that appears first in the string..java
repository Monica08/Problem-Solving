Problem Statement:

You are given a string s that contains no spaces. Find the character that occurs the
maximum number of times in s.Uppercase and lowercase letters are treated as different
characters. If several characters share the maximum count, print the one that appears first in the string.


import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int max = 0;
        char ans = ' ';

        for (int i = 0; i < s.length(); i++) {
            int count = 0;

            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    count++;
                }
            }

            if (count > max) {
                max = count;
                ans = s.charAt(i);
            }
        }

        System.out.println(ans);
    }
}


