package com.example.di;

import org.springframework.stereotype.Service;

@Service
public class EmailService {
    // simple method to simulate sending an email
    public String sendEmail(String msg) {
        return "Email sent: " + msg;
    }
}
