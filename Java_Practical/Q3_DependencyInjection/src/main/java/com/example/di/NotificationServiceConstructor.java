package com.example.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceConstructor {
    private final EmailService emailService;

    // constructor injection example
    @Autowired
    public NotificationServiceConstructor(EmailService emailService) {
        this.emailService = emailService;
    }

    public String notify(String msg) {
        return "Constructor: " + emailService.sendEmail(msg);
    }
}
