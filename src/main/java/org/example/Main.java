package org.example;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Вводите целые положительные числа: ");
        int user = scn.nextInt();
        int maxDigit = 0;

        int tempNumber = Math.abs(user);

        while (tempNumber > 0) {
            int currentDigit = tempNumber % 10;
            if (currentDigit > maxDigit) {
                maxDigit = currentDigit;
            }
            tempNumber /= 10;

        }

        System.out.println("Наибольшая цифра: " + maxDigit);
    }
}
