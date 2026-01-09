package com.hexa.citasmedicas.Infraestructura.Controller;

import com.hexa.citasmedicas.Aplication.Ports.In.RegistrarUsuarioUseCase;
import com.hexa.citasmedicas.Dominio.Model.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/frontend")
public class FrontendController {
    private final RegistrarUsuarioUseCase registrarUsuarioUseCase;

    public FrontendController(RegistrarUsuarioUseCase registrarUsuarioUseCase) {
        this.registrarUsuarioUseCase = registrarUsuarioUseCase;
    }

    @GetMapping("/usuarios")
    public ResponseEntity<List<Usuario>> obtenerUsuarios() {
        // Aquí puedes retornar una lista de usuarios o data simulada
        return ResponseEntity.ok(List.of());
    }

    @PostMapping("/registrar")
    public ResponseEntity<Usuario> registrarUsuario(@RequestBody Usuario usuario) {
        Usuario nuevo = registrarUsuarioUseCase.registrar(usuario);
        return ResponseEntity.ok(nuevo);
    }

    /**
     * 🔹 Endpoint de prueba simple (para verificar conexión Angular ↔ Spring)
     */
    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("✅ Conectado correctamente al backend Spring Boot");
    }
}
