package com.example;

public class NumberFormatter {

    public static String formatNumber(long number) {
        String numStr = String.valueOf(number);

        if (numStr.length() <= 4) {
            return numStr;
        }

        return String.format("%,d", number).replace(",", " ");
    }
}