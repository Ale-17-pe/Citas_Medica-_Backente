package com.hexa.citasmedicas.Infraestructura.Controller;

import com.hexa.citasmedicas.Aplication.Ports.In.*;
import com.hexa.citasmedicas.Aplication.Ports.Out.ListarCitasPorPacienteUseCase;
import com.hexa.citasmedicas.Dominio.Model.Cita;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/citas")
@CrossOrigin(origins = "http://localhost:4200")
public class CitaController {

    private final RegistrarCitaUseCase registrarCitaUseCase;
    private final CancelarCitaUseCase cancelarCitaUseCase;
    private final FinalizarCitaUseCase finalizarCitaUseCase;
    private final ReprogramarCitaUseCase reprogramarCitaUseCase;
    private final ListarCitasPorMedicoUseCase listarCitasPorMedicoUseCase;
    private final ListarCitasPorPacienteUseCase listarCitasPorPacienteUseCase;

    public CitaController(
            RegistrarCitaUseCase registrarCitaUseCase,
            CancelarCitaUseCase cancelarCitaUseCase,
            FinalizarCitaUseCase finalizarCitaUseCase,
            ReprogramarCitaUseCase reprogramarCitaUseCase,
            ListarCitasPorMedicoUseCase listarCitasPorMedicoUseCase,
            ListarCitasPorPacienteUseCase listarCitasPorPacienteUseCase
    ) {
        this.registrarCitaUseCase = registrarCitaUseCase;
        this.cancelarCitaUseCase = cancelarCitaUseCase;
        this.finalizarCitaUseCase = finalizarCitaUseCase;
        this.reprogramarCitaUseCase = reprogramarCitaUseCase;
        this.listarCitasPorMedicoUseCase = listarCitasPorMedicoUseCase;
        this.listarCitasPorPacienteUseCase = listarCitasPorPacienteUseCase;
    }

    // 🟢 Registrar cita
    @PreAuthorize("hasAnyRole('PACIENTE','ADMIN')")
    @PostMapping
    public ResponseEntity<Cita> registrar(@RequestBody Cita cita) {
        return ResponseEntity.ok(registrarCitaUseCase.registrar(cita));
    }

    // 🔴 Cancelar cita
    @PreAuthorize("hasAnyRole('PACIENTE','ADMIN')")
    @PutMapping("/{id}/cancelar")
    public ResponseEntity<Void> cancelar(@PathVariable Long id) {
        cancelarCitaUseCase.cancelar(id);
        return ResponseEntity.noContent().build();
    }

    // 🟢 Finalizar cita
    @PreAuthorize("hasAnyRole('MEDICO','ADMIN')")
    @PutMapping("/{id}/finalizar")
    public ResponseEntity<Void> finalizar(@PathVariable Long id) {
        finalizarCitaUseCase.finalizar(id);
        return ResponseEntity.noContent().build();
    }

    // 🔁 Reprogramar cita
    @PreAuthorize("hasAnyRole('PACIENTE','ADMIN')")
    @PutMapping("/{id}/reprogramar")
    public ResponseEntity<Void> reprogramar(@PathVariable Long id, @RequestParam String nuevaFecha) {
        LocalDateTime fecha = LocalDateTime.parse(nuevaFecha);
        reprogramarCitaUseCase.reprogramar(id, fecha);
        return ResponseEntity.noContent().build();
    }

    // 👨‍⚕️ Listar citas por médico
    @PreAuthorize("hasAnyRole('MEDICO','ADMIN')")
    @GetMapping("/medico/{idMedico}")
    public ResponseEntity<List<Cita>> listarPorMedico(@PathVariable Long idMedico) {
        return ResponseEntity.ok(listarCitasPorMedicoUseCase.listarPorMedico(idMedico));
    }

    // 👤 Listar citas por paciente
    @PreAuthorize("hasAnyRole('PACIENTE','ADMIN')")
    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<Cita>> listarPorPaciente(@PathVariable Long pacienteId) {
        return ResponseEntity.ok(listarCitasPorPacienteUseCase.listarPorPaciente(pacienteId));
    }
}
