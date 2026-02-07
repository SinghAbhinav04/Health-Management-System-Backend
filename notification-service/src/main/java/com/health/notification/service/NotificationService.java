package com.health.notification.service;

import com.health.notification.dto.NotificationRequest;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public void sendEmail(NotificationRequest request) {
        // Simulating Email Sending
        System.out.println("------------------------------------------------");
        System.out.println("Sending Email to: " + request.getRecipient());
        System.out.println("Subject: " + request.getSubject());
        System.out.println("Body: " + request.getMessage());
        System.out.println("------------------------------------------------");
     
    }
}
