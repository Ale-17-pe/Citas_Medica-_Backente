package com.hexa.citasmedicas.Infraestructura.Controller;

import com.hexa.citasmedicas.Aplication.Ports.In.GestionarMedicoUseCase;
import com.hexa.citasmedicas.Dominio.Model.Medico;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicos")
public class MedicoController {
    private final GestionarMedicoUseCase medicoUseCase;

    public MedicoController(GestionarMedicoUseCase medicoUseCase) {
        this.medicoUseCase = medicoUseCase;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Medico> registrar(@RequestBody Medico medico) {
        return ResponseEntity.ok(medicoUseCase.registrar(medico));
    }

    @PreAuthorize("hasAnyRole('ADMIN','PACIENTE')")
    @GetMapping
    public ResponseEntity<List<Medico>> listar() {
        return ResponseEntity.ok(medicoUseCase.listar());
    }

    @PreAuthorize("hasAnyRole('ADMIN','PACIENTE','MEDICO')")
    @GetMapping("/{id}")
    public ResponseEntity<Medico> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(medicoUseCase.obtenerPorId(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','PACIENTE')")
    @GetMapping("/especialidad/{especialidad}")
    public ResponseEntity<List<Medico>> listarPorEspecialidad(@PathVariable String especialidad) {
        return ResponseEntity.ok(medicoUseCase.listarPorEspecialidad(especialidad));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        medicoUseCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
