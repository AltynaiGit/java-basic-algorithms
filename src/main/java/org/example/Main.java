package org.example;

import java.util.Scanner;

public class Main {
    public static void main() {
        Scanner scn = new Scanner(System.in);
        System.out.print("Напишите слово чтобы развернить задом наперёд: ");
        String user = scn.nextLine();
        String reversed = new StringBuilder(user).reverse().toString();
        System.out.println("Результат: " + reversed);
    }
}

