package com.tp_bank_ynpv.demo.infrastructure.driving.dto.stockQuote;

import com.tp_bank_ynpv.demo.domain.type.Currency;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Schema(description = "Requête de création d'une cotation boursière")
public record SaveStockQuoteRequest(
        @NotBlank(message = "Le symbole boursier est obligatoire")
        @Size(max = 20, message = "Le symbole ne doit pas dépasser 20 caractères")
        @Schema(
                description = "Symbole boursier de l'action",
                example = "AAPL",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        String symbol,

        @NotBlank(message = "Le nom de l'entreprise est obligatoire")
        @Size(max = 150, message = "Le nom de l'entreprise ne doit pas dépasser 150 caractères")
        @Schema(
                description = "Nom de l'entreprise cotée en bourse",
                example = "Apple Inc.",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        String company,

        @NotNull(message = "Le prix de l'action est obligatoire")
        @DecimalMin(value = "0.0001", message = "Le prix doit être supérieur à zéro")
        @Digits(integer = 11, fraction = 4, message = "Le prix doit contenir au maximum 11 chiffres entiers et 4 décimales")
        @Schema(
                description = "Dernier cours connu de l'action",
                example = "278.50",
                minimum = "0.0001",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        BigDecimal price,

        @NotNull(message = "La devise est obligatoire")
        @Schema(
                description = "Devise dans laquelle le cours est exprimé",
                example = "USD",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        Currency currency,

        @NotNull(message = "Le pourcentage de variation est obligatoire")
        @Digits(integer = 4, fraction = 4, message = "La variation doit contenir au maximum 4 chiffres entiers et 4 décimales")
        @Schema(
                description = "Variation du cours en pourcentage par rapport à la référence précédente. Une valeur négative indique une baisse",
                example = "1.25",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        BigDecimal changePercent
) {
}
