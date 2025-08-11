package com.microservice.email.services.email;

import com.microservice.email.domain.email.Email;
import com.microservice.email.domain.email.StatusEmail;
import com.microservice.email.repositories.email.EmailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EmailService {
    @Autowired
    private EmailRepository emailRepository;

    @Autowired
    private JavaMailSender emailSender;

    public Email sendEmail(Email email) {
        email.setSendDateEmail(LocalDateTime.now());

        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setFrom(email.getEmailFrom());
            msg.setTo(email.getEmailTo());
            msg.setSubject(email.getSubject());
            msg.setText(email.getText());
            emailSender.send(msg);
            email.setStatusEmail(StatusEmail.SENT);
        } catch (MailException e) {
            email.setStatusEmail(StatusEmail.ERROR);
        } finally {
            return emailRepository.save(email);
        }
    }
}
