package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Введите палиндромное число: ");
        int userAnswer = scn.nextInt();

        class Palindrome {
            static boolean isPalindrome(String userAns){
                int length = userAns.length();
                for (int i = 0; i < (length / 2); i++) {
                    if (userAns.charAt(i) != userAns.charAt(length - i - 1)) {
                        return false;
                    }
                }
                return true;
            }
        }

        System.out.println(userAnswer + " is palindrome: "
                + Palindrome.isPalindrome(String.valueOf(userAnswer)));
    }
}
