package com.example.demo;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class BCryptDemo {

    public static void main(String[] args) {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String password = "dummy123";

        String encoded1 = encoder.encode(password);
        String encoded2 = encoder.encode(password);

        System.out.println("First Hash: " + encoded1);
        System.out.println("Second Hash: " + encoded2);

        System.out.println("Matching: " +
                encoder.matches(password, encoded1));

        System.out.println("Wrong Password: " +
                encoder.matches("wrong123", encoded1));
    }
}