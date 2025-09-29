package com.pluralsight;

public class Format {
    public static void main(String[] args) {
        System.out.println(formatName("Michael", "Elliston"));


    }
    public static String formatName(String first, String last) {
        return String.format("%s, %s", last, first);

    }
}
