package com.tp_bank_ynpv.demo.infrastructure.driving.dto;

import java.time.LocalDateTime;

public record ValidationErrorDTO(
        LocalDateTime timestamp,
        int status,
        String error,
        String message
) {
}
