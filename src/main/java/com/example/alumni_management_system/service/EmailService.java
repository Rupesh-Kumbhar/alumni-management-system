package com.example.alumni_management_system.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;

    @Async
    public void sendInvitation(String to, String name) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(to);
        msg.setSubject("Invitation to Alumni System");
        msg.setText("Dear " + name + ",\n\nYou are invited to join our Alumni Management System. Please register at: http://localhost:8080/register\n\nBest regards,\nCollege Alumni Team");
        mailSender.send(msg);
    }

    public void sendBulkInvitations(List<String> emails) {
        for (String email : emails) {
            sendInvitation(email, "Alumni");
        }
    }
}
