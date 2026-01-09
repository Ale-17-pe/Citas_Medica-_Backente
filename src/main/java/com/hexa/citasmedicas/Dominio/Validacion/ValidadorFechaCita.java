package com.hexa.citasmedicas.Dominio.Validacion;

import com.hexa.citasmedicas.Dominio.Model.Cita;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ValidadorFechaCita {
    public void validar(Cita cita) {
        LocalDateTime fecha = cita.getFechaHora();

        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de la cita no puede ser nula.");
        }

        if (fecha.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("La fecha de la cita no puede estar en el pasado.");
        }

        if (fecha.isAfter(LocalDateTime.now().plusMonths(6))) {
            throw new IllegalArgumentException("No se pueden registrar citas con más de 6 meses de anticipación.");
        }
    }
}