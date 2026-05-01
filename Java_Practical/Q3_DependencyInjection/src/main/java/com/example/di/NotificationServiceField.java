package com.example.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceField {
    // field injection example
    @Autowired
    private EmailService emailService;

    public String notify(String msg) {
        return "Field: " + emailService.sendEmail(msg);
    }
}
