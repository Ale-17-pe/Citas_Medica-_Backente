package com.hexa.citasmedicas.Infraestructura.Controller;

import com.hexa.citasmedicas.Dominio.Enum.Role;
import com.hexa.citasmedicas.Dominio.Model.Paciente;
import com.hexa.citasmedicas.Dominio.Model.Usuario;
import com.hexa.citasmedicas.Dominio.Service.PacienteService; // ← Esta import ya está
import com.hexa.citasmedicas.Dominio.Service.UsuarioService;
import com.hexa.citasmedicas.Infraestructura.Repository.Model.AuthRequest;
import com.hexa.citasmedicas.Infraestructura.Repository.Model.AuthResponse;
import com.hexa.citasmedicas.Infraestructura.Repository.Model.RegisterRequest;
import com.hexa.citasmedicas.Infraestructura.Security.JWT.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final UsuarioService usuarioService;
    private final PacienteService pacienteService; // ← Esta variable ya está
    private final JwtService jwtService;
    private final AuthenticationManager authManager;

    // ← CORREGIR el constructor para incluir PacienteService
    public AuthController(UsuarioService usuarioService,
                          PacienteService pacienteService, // ← Agregar este parámetro
                          JwtService jwtService,
                          AuthenticationManager authManager) {
        this.usuarioService = usuarioService;
        this.pacienteService = pacienteService; // ← Inicializar
        this.jwtService = jwtService;
        this.authManager = authManager;
    }

    // 🟢 Registro (sin cambios)
    @PostMapping("/register")
    public ResponseEntity<?> registrar(@Valid @RequestBody RegisterRequest request) {
        try {
            System.out.println("🎯 DEBUG COMPLETO - INICIO:");
            System.out.println("Nombre: " + request.getNombre());
            System.out.println("DNI: " + request.getDni());
            System.out.println("Email: " + request.getEmail());
            System.out.println("Role: " + request.getRole());

            if (request.getDni() == null || request.getDni().trim().isEmpty()) {
                System.err.println("❌ ERROR: DNI es null o vacío en el DTO");
                return ResponseEntity.badRequest().body("El DNI es obligatorio");
            }

            System.out.println("✅ DNI verificado: " + request.getDni());

            Role role;
            try {
                role = Role.valueOf(request.getRole().toUpperCase());
                System.out.println("✅ Role convertido: " + role);
            } catch (IllegalArgumentException e) {
                System.err.println("❌ Error convirtiendo role: " + e.getMessage());
                return ResponseEntity.badRequest().body("Rol inválido: " + request.getRole());
            }

            // Convertir RegisterRequest a Usuario
            Usuario usuario = Usuario.builder()
                    .nombre(request.getNombre())
                    .dni(request.getDni())
                    .email(request.getEmail())
                    .password(request.getPassword())
                    .role(role)
                    .activo(true)
                    .build();

            Usuario nuevo = usuarioService.registrar(usuario);
            System.out.println("✅ Usuario guardado exitosamente: " + nuevo.getId());

            return ResponseEntity.ok(nuevo);

        } catch (Exception e) {
            System.err.println("💥 ERROR CRÍTICO en registro: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // 🔐 Login CORREGIDO
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        try {
            Authentication auth = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );

            User userDetails = (User) auth.getPrincipal();
            String token = jwtService.generateToken(userDetails);

            // ✅ Buscar usuario completo
            Usuario usuario = usuarioService.obtenerPorEmail(request.getEmail());
            System.out.println("🔍 Usuario encontrado en login:");
            System.out.println("  - Email: " + usuario.getEmail());
            System.out.println("  - Role: " + usuario.getRole());
            System.out.println("  - Paciente en usuario: " + (usuario.getPaciente() != null ? "SÍ" : "NO"));

            // 🧩 Obtener ID del paciente si aplica
            Long pacienteId = null;
            if ("PACIENTE".equalsIgnoreCase(usuario.getRole().name())) {
                // Primero intentar obtener el paciente desde el usuario
                if (usuario.getPaciente() != null) {
                    pacienteId = usuario.getPaciente().getId();
                    System.out.println("✅ Paciente encontrado en relación, ID: " + pacienteId);
                } else {
                    // Si no está en la relación, buscar por email
                    System.out.println("🔍 Buscando paciente por email: " + usuario.getEmail());
                    try {
                        Paciente paciente = pacienteService.obtenerPorEmail(usuario.getEmail());
                        pacienteId = paciente.getId();
                        System.out.println("✅ Paciente encontrado por email, ID: " + pacienteId);
                    } catch (RuntimeException e) {
                        System.out.println("⚠️  No se encontró paciente para el email: " + usuario.getEmail());
                    }
                }
            }

            // ✅ Respuesta final
            AuthResponse response = new AuthResponse(
                    token,
                    usuario.getRole().name(),
                    usuario.getNombre(),
                    usuario.getEmail(),
                    pacienteId
            );

            System.out.println("🎯 Respuesta de login final:");
            System.out.println("  - Role: " + response.getRole());
            System.out.println("  - Paciente ID: " + response.getPacienteId());

            return ResponseEntity.ok(response);

        } catch (AuthenticationException e) {
            System.err.println("❌ Error de autenticación: " + e.getMessage());
            return ResponseEntity.status(401).build();
        } catch (Exception e) {
            System.err.println("💥 Error inesperado en login: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(500).build();
        }
    }
}