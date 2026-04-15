package com.example;

import java.util.Scanner;

public class InputHandler {
    static Scanner scanner = new Scanner(System.in);
    
    public static long readNumber() {
        while (true) {
            try {
                System.out.print("Adj meg egy számot: ");
                return Long.parseLong(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Hibás szám, próbáld újra!");
            }
    }
}
}
