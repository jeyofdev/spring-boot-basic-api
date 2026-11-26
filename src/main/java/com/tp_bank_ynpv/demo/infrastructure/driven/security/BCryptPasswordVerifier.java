package com.tp_bank_ynpv.demo.infrastructure.driven.security;

import com.tp_bank_ynpv.demo.domain.port.PasswordVerifier;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BCryptPasswordVerifier implements PasswordVerifier {
        private final PasswordEncoder passwordEncoder;

        public BCryptPasswordVerifier(PasswordEncoder passwordEncoder) {
            this.passwordEncoder = passwordEncoder;
        }

        @Override
        public boolean matches(String rawPassword, String encodedPassword) {
            return passwordEncoder.matches(rawPassword, encodedPassword);
        }
}
