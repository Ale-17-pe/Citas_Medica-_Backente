package com.hexa.citasmedicas.Infraestructura.Controller;

import com.hexa.citasmedicas.Infraestructura.Repository.Entity.UsuarioEntity;
import com.hexa.citasmedicas.Infraestructura.Repository.Repository.UsuarioJpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioJpaRepository usuarioRepository;

    public UsuarioController(UsuarioJpaRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }


    // 🔹 Endpoint para obtener todos los usuarios (solo ADMIN)
    @GetMapping
    public ResponseEntity<?> listarUsuarios() {
        return ResponseEntity.ok(usuarioRepository.findAll());
    }

    // 🔹 Endpoint para obtener los datos del usuario autenticado
    @GetMapping("/me")
    public ResponseEntity<?> obtenerPerfil(Authentication authentication) {
        String email = authentication.getName(); // email extraído del token JWT
        Optional<UsuarioEntity> usuarioOpt = usuarioRepository.findByEmail(email);
        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(usuarioOpt.get());
    }

    // 🔹 Endpoint para obtener un usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return usuarioRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}