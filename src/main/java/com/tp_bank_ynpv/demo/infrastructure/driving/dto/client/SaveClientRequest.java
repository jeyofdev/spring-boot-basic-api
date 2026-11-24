package com.tp_bank_ynpv.demo.infrastructure.driving.dto.client;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Requête de création d'un client")
public record SaveClientRequest(
        @Schema(description = "Prénom du client", example = "Jean")
        @NotBlank(message = "Le prénom est obligatoire")
        @Size(
                min = 2,
                max = 20,
                message = "Le prénom doit contenir entre 2 et 20 caractères"
        )
        String firstName,

        @Schema(description = "Nom de famille du client", example = "Dupont")
        @NotBlank(message = "Le nom est obligatoire")
        @Size(
                min = 2,
                max = 20,
                message = "Le nom doit contenir entre 2 et 20 caractères"
        )
        String lastName
) {
}
