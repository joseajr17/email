package com.microservice.email.controllers;

import com.microservice.email.domain.email.Email;
import com.microservice.email.dtos.email.EmailRequestDTO;
import com.microservice.email.dtos.email.EmailResponseDTO;
import com.microservice.email.services.email.EmailService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/email-api")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/seding-email")
    public ResponseEntity<EmailResponseDTO> sendingEmail(@RequestBody @Valid EmailRequestDTO body) {
        Email newEmail = new Email();
        BeanUtils.copyProperties(body, newEmail);
        emailService.sendEmail(newEmail);
        EmailResponseDTO emailResponseDTO = toEmailResponseDTO(newEmail);

        return ResponseEntity.status(201).body(emailResponseDTO);
    }

    private EmailResponseDTO toEmailResponseDTO(Email email) {
        return new EmailResponseDTO(email.getId(), email.getOwnerRef(), email.getEmailFrom(), email.getEmailTo(), email.getSubject(), email.getText(), email.getSendDateEmail(), email.getStatusEmail());
    }

}
