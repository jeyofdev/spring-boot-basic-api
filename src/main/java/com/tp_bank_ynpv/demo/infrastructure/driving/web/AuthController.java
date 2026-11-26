package com.tp_bank_ynpv.demo.infrastructure.driving.web;

import com.tp_bank_ynpv.demo.domain.model.User;
import com.tp_bank_ynpv.demo.domain.port.TokenGenerator;
import com.tp_bank_ynpv.demo.domain.usecase.auth.LoginUser;
import com.tp_bank_ynpv.demo.domain.usecase.auth.RegisterUser;
import com.tp_bank_ynpv.demo.infrastructure.driving.dto.web.LoginRequestDTO;
import com.tp_bank_ynpv.demo.infrastructure.driving.dto.web.LoginResponseDTO;
import com.tp_bank_ynpv.demo.infrastructure.driving.dto.web.RegisterRequest;
import com.tp_bank_ynpv.demo.infrastructure.driving.dto.web.RegisterResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final RegisterUser registerUser;
    private final LoginUser loginUser;
    private final PasswordEncoder passwordEncoder;
    private final TokenGenerator tokenGenerator;


    public AuthController(
            RegisterUser registerUser,
            LoginUser loginUser,
            PasswordEncoder passwordEncoder,
            TokenGenerator tokenGenerator
    ) {
        this.registerUser = registerUser;
        this.loginUser = loginUser;
        this.passwordEncoder = passwordEncoder;
        this.tokenGenerator = tokenGenerator;
    }

    @PostMapping("/register")
    @Transactional
    public ResponseEntity<RegisterResponseDTO> register(
            @Valid @RequestBody RegisterRequest request
    ) {
        String passwordHash = passwordEncoder.encode(
                request.password()
        );

        try {
            User user = registerUser.run(
                    request.firstName(),
                    request.lastName(),
                    request.email(),
                    passwordHash
            );

            RegisterResponseDTO response = new RegisterResponseDTO(
                    user.id(),
                    user.clientId(),
                    user.email()
            );

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(response);

        } catch (IllegalArgumentException exception) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    exception.getMessage()
            );
        }
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @RequestBody LoginRequestDTO request
    ) {
        try {
            User user = loginUser.run(
                    request.email(),
                    request.password()
            );

            String token = tokenGenerator.generateToken(
                    user.id(),
                    user.email(),
                    user.clientId()
            );

            LoginResponseDTO response = new LoginResponseDTO(
                    user.id(),
                    user.clientId(),
                    user.email(),
                    token,
                    "Bearer"
            );

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException exception) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Identifiants invalides"
            );
        }
    }
}
