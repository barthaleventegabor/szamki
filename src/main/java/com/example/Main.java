package com.example;

public class Main {
    public static void main(String[] args) {
        long number = InputHandler.readNumber();
        String formatted = NumberFormatter.formatNumber(number);

        System.out.println("Eredmény: " + formatted);
    }
}