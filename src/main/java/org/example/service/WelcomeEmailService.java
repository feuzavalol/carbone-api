package org.example.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.StreamUtils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
public class WelcomeEmailService {

    private final JavaMailSender mailSender;

    @Value("classpath:email/user.txt")
    private Resource instructionsFile;

    @Value("${app.mail.from}")
    private String from;

    public WelcomeEmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Async
    public void sendWelcomeEmail(String to, String name, String tempPassword) {
        try {
            String instructions = StreamUtils.copyToString(
                    instructionsFile.getInputStream(), StandardCharsets.UTF_8);

            String body = """
                Hi %s,

                Your account has been created.
                Temporary password: %s
                (You will be asked to change it on first login.)

                %s
                """.formatted(name, tempPassword, instructions);

            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setFrom(from);
            msg.setTo(to);
            msg.setSubject("Welcome to YourApp");
            msg.setText(body);
            mailSender.send(msg);
        } catch (IOException | MailException e) {
            // log it; don't fail the registration because of an email problem
            System.out.println("Failed to send welcome email to {}" + to + e);

            throw new RuntimeException("Failed to send welcome email to {}" + to + e);
        }
    }
}