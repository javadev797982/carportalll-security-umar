package com.carportallll;

import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

//to understand encryption
public class A {
    public static void main(String[] args) {
        //this is default encryption
//        PasswordEncoder encrypt =new BCryptPasswordEncoder();
//        System.out.println(encrypt.encode("testing"));
        //but we will customize
        //String password = BCrypt.hashpw("testing", BCrypt.gensalt(3));//means 2 per power 3 times encryption will happen
        //System.out.println(password);
        //to get the password directly
        System.out.println(new BCryptPasswordEncoder().encode("testing"));

    }
}
