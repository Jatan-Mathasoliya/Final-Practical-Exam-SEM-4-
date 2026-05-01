package com.example.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceSetter {
    private EmailService emailService;

    // setter injection example
    @Autowired
    public void setEmailService(EmailService emailService) {
        this.emailService = emailService;
    }

    public String notify(String msg) {
        return "Setter: " + emailService.sendEmail(msg);
    }
}
