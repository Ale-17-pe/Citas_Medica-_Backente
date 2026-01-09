package com.hexa.citasmedicas.Dominio.Validacion;

import com.hexa.citasmedicas.Aplication.Ports.Out.CitaRepositoryPort;
import com.hexa.citasmedicas.Dominio.Enum.EstadoCita;
import com.hexa.citasmedicas.Dominio.Model.Cita;
import org.springframework.stereotype.Component;

@Component
public class ValidadorCitaUnicaPaciente {

    private final CitaRepositoryPort citaRepository;

    public ValidadorCitaUnicaPaciente(CitaRepositoryPort citaRepository) {
        this.citaRepository = citaRepository;
    }

    public void validar(Cita cita) {
        if (cita.getPaciente() == null || cita.getPaciente().getId() == null) {
            throw new IllegalArgumentException("Debe asignarse un paciente a la cita.");
        }

        boolean yaTieneCita = citaRepository.listar().stream()
                .anyMatch(c -> c.getPaciente() != null
                        && c.getPaciente().getId().equals(cita.getPaciente().getId())
                        && (c.getEstado() == EstadoCita.PENDIENTE || c.getEstado() == EstadoCita.ACTIVA));

        if (yaTieneCita) {
            throw new IllegalStateException("El paciente ya tiene una cita activa o pendiente registrada.");
        }
    }
}