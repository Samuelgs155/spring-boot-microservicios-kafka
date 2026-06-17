package org.java.jdbc.security.notificationservice.service;

import org.springframework.stereotype.Service;

@Service
public class SmsService {

    public void sendSms(String phoneNumber, String message) {
        System.out.println("Enviando SMS a " + phoneNumber);
        System.out.println("Mensaje: " + message);
    }
}
