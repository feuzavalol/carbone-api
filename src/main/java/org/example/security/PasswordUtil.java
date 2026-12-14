package org.example.security;

import java.util.Random;

public class PasswordUtil {

    public static void test(){
        System.out.println(generate(14));
    }

    public static String generate(int size){
        String Capital_chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String Small_chars = "abcdefghijklmnopqrstuvwxyz";
        String numbers = "0123456789";
        String symbols = "!@#$%*_=+?)~<>";

        String values = Capital_chars + Small_chars +
                numbers + symbols;

        // Using random method
        Random rndm_method = new Random();

        StringBuilder password = new StringBuilder();

        for (int i = 0; i < size; i++)
        {
            password.append(values.charAt(rndm_method.nextInt(values.length())));

        }
        return password.toString();
    }
}
