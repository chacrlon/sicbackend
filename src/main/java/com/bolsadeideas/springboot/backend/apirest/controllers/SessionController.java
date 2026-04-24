package com.bolsadeideas.springboot.backend.apirest.controllers;

import com.bolsadeideas.springboot.backend.apirest.models.services.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class SessionController {

    @Autowired
    private SessionService sessionService;

    @PostMapping("/registerSession")
    public ResponseEntity<?> registerSession(@RequestBody Map<String, String> payload,
                                             @RequestHeader(value = "Authorization", required = false) String authHeader) {
        String codUsuario = payload.get("codUsuario");
        String token = null;
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        } else {
            token = payload.get("sessionToken");
        }
        if (codUsuario == null || token == null) {
            return ResponseEntity.badRequest().body(Collections.singletonMap("error", "Faltan datos"));
        }
        boolean ok = sessionService.registrarSesion(codUsuario, token);
        if (ok) {
            return ResponseEntity.ok(Collections.singletonMap("status", "success"));
        } else {
            return ResponseEntity.status(500).body(Collections.singletonMap("status", "error"));
        }
    }

    @PostMapping("/heartbeat")
    public ResponseEntity<?> heartbeat(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7);
        String codUsuario = sessionService.getCodUsuarioByToken(token);
        if (codUsuario == null) {
            return ResponseEntity.status(401).body(Collections.singletonMap("error", "Sesión no encontrada"));
        }
        boolean updated = sessionService.actualizarActividad(codUsuario);
        return updated ? ResponseEntity.ok(Collections.singletonMap("status", "ok"))
                       : ResponseEntity.status(500).body(Collections.singletonMap("error", "No se pudo actualizar"));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7);
        String codUsuario = sessionService.getCodUsuarioByToken(token);
        if (codUsuario != null) {
            sessionService.cerrarSesion(codUsuario);
        }
        return ResponseEntity.ok(Collections.singletonMap("status", "ok"));
    }

}