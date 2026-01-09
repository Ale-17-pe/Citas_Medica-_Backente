package com.hexa.citasmedicas.Infraestructura.Controller;

import com.hexa.citasmedicas.Aplication.Ports.In.GestionarPacienteUseCase;
import com.hexa.citasmedicas.Dominio.Model.Paciente;
import com.hexa.citasmedicas.Infraestructura.Security.JWT.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    private final GestionarPacienteUseCase pacienteUseCase;
    private final JwtService jwtService;


    public PacienteController(GestionarPacienteUseCase pacienteUseCase, JwtService jwtService) {
        this.pacienteUseCase = pacienteUseCase;
        this.jwtService = jwtService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','PACIENTE')")
    @PostMapping
    public ResponseEntity<Paciente> registrar(@RequestBody Paciente paciente) {
        return ResponseEntity.ok(pacienteUseCase.registrar(paciente));
    }

    @PreAuthorize("hasAnyRole('ADMIN','MEDICO')")
    @GetMapping
    public ResponseEntity<List<Paciente>> listar() {
        return ResponseEntity.ok(pacienteUseCase.listar());
    }

    @PreAuthorize("hasAnyRole('ADMIN','MEDICO','PACIENTE')")
    @GetMapping("/{id}")
    public ResponseEntity<Paciente> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pacienteUseCase.obtenerPorId(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pacienteUseCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Paciente> actualizar(@PathVariable Long id, @RequestBody Paciente nuevosDatos) {
        Paciente actualizado = pacienteUseCase.actualizar(id, nuevosDatos);
        return ResponseEntity.ok(actualizado);
    }
}
