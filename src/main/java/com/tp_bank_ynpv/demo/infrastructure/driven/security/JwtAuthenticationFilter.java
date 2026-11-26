
package com.tp_bank_ynpv.demo.infrastructure.driven.security;

import com.tp_bank_ynpv.demo.domain.security.AuthenticatedUser;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        // Récupération du header Authorization
        String authorization = request.getHeader("Authorization");

        // Aucun JWT fourni : continuer la chaîne de filtres
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Extraction du JWT
        String token = authorization.substring(7);

        // Vérification du JWT
        if (jwtService.isTokenValid(token)
                && SecurityContextHolder.getContext().getAuthentication() == null) {

            // Extraction des informations utilisateur
            String userId = jwtService.extractUserId(token);
            String email = jwtService.extractEmail(token);
            String clientId = jwtService.extractClientId(token);

            // Création de l'utilisateur authentifié
            AuthenticatedUser user = new AuthenticatedUser(
                    userId,
                    clientId,
                    email
            );

            // Création de l'authentification Spring Security
            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(
                            user,
                            null,
                            List.of()
                    );

            // Enregistrement dans le SecurityContext
            SecurityContextHolder.getContext()
                    .setAuthentication(authentication);
        }

        // Continuer la chaîne de filtres
        filterChain.doFilter(request, response);
    }
}
