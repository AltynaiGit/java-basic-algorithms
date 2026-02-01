package org.example;

import java.util.Scanner;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Напишите слово для подсчета количество гласных букв в слове: ");
        String input = sc.nextLine().toLowerCase();
        int count = 0;

        for (char c : input.toCharArray()) {
            if ("aeiou".indexOf(c) != -1) {
                count++;
            }
        }

        System.out.println(count);
    }
}

