package com.hexa.citasmedicas.Dominio.Validacion;

import com.hexa.citasmedicas.Aplication.Ports.Out.CitaRepositoryPort;
import com.hexa.citasmedicas.Dominio.Enum.EstadoCita;
import com.hexa.citasmedicas.Dominio.Model.Cita;
import org.springframework.stereotype.Component;

@Component
public class ValidadorDisponibilidadMedico {
    private final CitaRepositoryPort citaRepository;

    public ValidadorDisponibilidadMedico(CitaRepositoryPort citaRepository) {
        this.citaRepository = citaRepository;
    }

    public void validar(Cita cita) {
        if (cita.getMedico() == null || cita.getMedico().getId() == null) {
            throw new IllegalArgumentException("Debe asignarse un médico a la cita.");
        }

        boolean medicoOcupado = citaRepository.listar().stream()
                .anyMatch(c -> c.getMedico() != null
                        && c.getMedico().getId().equals(cita.getMedico().getId())
                        && c.getFechaHora().equals(cita.getFechaHora())
                        && (c.getEstado() == EstadoCita.PENDIENTE || c.getEstado() == EstadoCita.ACTIVA));

        if (medicoOcupado) {
            throw new IllegalStateException("El médico ya tiene una cita programada en ese horario.");
        }
    }
}
