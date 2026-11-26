package com.tp_bank_ynpv.demo.domain.usecase.auth;

import com.tp_bank_ynpv.demo.domain.model.User;
import com.tp_bank_ynpv.demo.domain.port.PasswordVerifier;
import com.tp_bank_ynpv.demo.domain.port.UserRepository;

public class LoginUser {
    private final UserRepository userRepository;
    private final PasswordVerifier passwordVerifier;

    public LoginUser(
            UserRepository userRepository,
            PasswordVerifier passwordVerifier
    ) {
        this.userRepository = userRepository;
        this.passwordVerifier = passwordVerifier;
    }

    public User run(String email, String password) {

        String normalizedEmail = email.trim().toLowerCase();

        User user = userRepository.findByEmail(normalizedEmail)
                .orElseThrow(() ->
                        new IllegalArgumentException("Identifiants invalides")
                );

        boolean validPassword = passwordVerifier.matches(
                password,
                user.passwordHash()
        );

        if (!validPassword) {
            throw new IllegalArgumentException("Identifiants invalides");
        }

        return user;
    }
}
