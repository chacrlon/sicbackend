package com.bolsadeideas.springboot.backend.apirest.security;

import com.bolsadeideas.springboot.backend.apirest.models.services.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Component
public class SessionValidationFilter extends OncePerRequestFilter {

    @Autowired
    private SessionService sessionService;

    private final List<String> excludedPaths = Arrays.asList(
        "/api/registerSession", 
        "/api/heartbeat", 
        "/api/login", 
        "/api/refresh"
    );

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {
        String path = request.getRequestURI();
        if (excludedPaths.stream().anyMatch(path::contains)) {
            chain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            // Obtener el cod_usuario a partir del token
            String codUsuario = sessionService.getCodUsuarioByToken(token);
            if (codUsuario != null) {
                boolean isValid = sessionService.validarSesion(codUsuario, token);
                if (isValid) {
                    chain.doFilter(request, response);
                    return;
                }
            }
        }
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.getWriter().write("{\"error\":\"Sesión inválida o cerrada en otro dispositivo\"}");
    }

    private String extractCodUsuarioFromToken(String token) {
        // Implementa igual que en SessionController
        try {
            String[] parts = token.split("\\.");
            if (parts.length > 1) {
                String payload = new String(java.util.Base64.getDecoder().decode(parts[1]));
                if (payload.contains("\"codUsuario\":")) {
                    return payload.split("\"codUsuario\":\"")[1].split("\"")[0];
                }
            }
        } catch (Exception e) { }
        return "desconocido";
    }
}