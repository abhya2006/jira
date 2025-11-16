package com.example.jira;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class Encode {
    public static void main(String[] args) {
        String encoded = new BCryptPasswordEncoder().encode("abhay123");
        System.out.println(encoded);
    }
}
