package com.ofss.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordHashGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder enc = new BCryptPasswordEncoder();
        // change strings below to whatever passwords you want to hash
        System.out.println("Sinchana -> " + enc.encode("Sinchana123"));
        System.out.println("Anjana   -> " + enc.encode("Anjana123"));
        System.out.println("Darshan  -> " + enc.encode("Darshan123"));
        System.out.println("Divya    -> " + enc.encode("Divya123"));
    }
}
