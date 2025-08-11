package com.microservice.email.dtos.email;

import com.microservice.email.domain.email.StatusEmail;

import java.time.LocalDateTime;
import java.util.UUID;

public record EmailResponseDTO(
        UUID id,
        String ownerRef,
        String emailFrom,
        String emailTo,
        String subject,
        String text,
        LocalDateTime sendDateEmail,
        StatusEmail statusEmail
) {
}
