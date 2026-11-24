package com.tp_bank_ynpv.demo.infrastructure.driving.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ClientDTO(
        String id,
        String firstName,
        String lastName
) {
}
