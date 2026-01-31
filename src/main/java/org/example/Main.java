package org.example;

import javax.xml.transform.sax.SAXResult;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scn = new Scanner(System.in);

        System.out.print("Вводите числа: ");
        int intNum = scn.nextInt();

        if (intNum <= 0) {
            System.out.println("Error");
        }
        String sb = new StringBuilder(String.valueOf(intNum)).reverse().toString();
        int reversed = Integer.parseInt(sb);

        System.out.println("Ввод: " + intNum);
        System.out.println("Вывод: " + reversed);
    }
}
