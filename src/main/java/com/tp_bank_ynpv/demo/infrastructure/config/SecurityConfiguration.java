
package com.tp_bank_ynpv.demo.infrastructure.config;

import com.tp_bank_ynpv.demo.infrastructure.driven.security.JwtAuthenticationFilter;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtAuthenticationFilter jwtAuthenticationFilter
    ) throws Exception {

        return http

                // Désactivation CSRF : authentification JWT stateless
                .csrf(AbstractHttpConfigurer::disable)

                // Aucune session HTTP
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // Gestion des autorisations
                .authorizeHttpRequests(auth -> auth

                        // Pages HTML accessibles sans authentification
                        .requestMatchers(
                                HttpMethod.GET,
                                "/",
                                "/auth/login",
                                "/auth/register",
                                "/clients",
                                "/clients/**"
                        ).permitAll()

                        // Ressources statiques
                        .requestMatchers(
                                HttpMethod.GET,
                                "/css/**",
                                "/js/**",
                                "/images/**",
                                "/assets/**",
                                "/webjars/**",
                                "/favicon.ico"
                        ).permitAll()

                        // Endpoints d'authentification
                        .requestMatchers(
                                HttpMethod.POST,
                                "/auth/login",
                                "/auth/register"
                        ).permitAll()

                        // Swagger
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**"
                        ).permitAll()

                        // Toutes les API nécessitent un JWT valide
                        .requestMatchers("/api/**").authenticated()

                        // Toute autre route reste protégée
                        .anyRequest().authenticated()
                )

                // Désactivation HTTP Basic et formulaire Spring Security
                .httpBasic(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)

                // Filtre JWT avant UsernamePasswordAuthenticationFilter
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                )

                // Gestion des erreurs d'authentification
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint((request, response, authException) -> {
                            response.sendError(
                                    HttpServletResponse.SC_UNAUTHORIZED,
                                    "Unauthorized"
                            );
                        })
                )

                .build();
    }
}
