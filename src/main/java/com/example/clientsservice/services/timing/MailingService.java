package com.example.clientsservice.services.timing;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.stereotype.Service;

@Service
public class MailingService {
    static final String subject = "Account expiry";

    @Bean
    public JavaMailSender getMailSender(){
        return new JavaMailSenderImpl();
    }

    @Autowired
    JavaMailSender mailSender;

    public void sendMail(String email, String accountCode){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject(subject);
        message.setText("Привет галава: " + accountCode);
        mailSender.send(message);
    }
}
