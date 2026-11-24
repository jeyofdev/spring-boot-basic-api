package com.tp_bank_ynpv.demo.infrastructure.driving.dto.account;

import com.tp_bank_ynpv.demo.domain.type.AccountTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record SaveAccountRequest(
        @Schema(description = "l'identifiant du client", example = "01M86M92ZKZAAF8XJCYMK15DT7")
        @NotBlank
        String clientId,

        @Schema(description = "le nom du client", example = "Jean")
        @NotBlank
        @Size(max = 100)
        String name,

        @Schema(description = "le type de compte", example = "COURANT")
        @NotNull
        AccountTypeEnum type,

        @Schema(description = "le solde actuel du compte", example = "1500.00")
        @NotNull
        @DecimalMin("0.00")
        BigDecimal balance

) {}
