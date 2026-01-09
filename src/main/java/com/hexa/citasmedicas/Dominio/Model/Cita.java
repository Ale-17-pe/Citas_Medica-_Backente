package com.hexa.citasmedicas.Dominio.Model;

import com.hexa.citasmedicas.Dominio.Enum.EstadoCita;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter @Setter
public class Cita {

    private Long id;
    private LocalDateTime fechaHora;
    private String motivo;
    private EstadoCita estado;
    private String observaciones;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;

    private Paciente paciente;
    private Medico medico;

    public void cancelar() {
        if (estado == EstadoCita.FINALIZADA)
            throw new IllegalStateException("No se puede cancelar una cita finalizada.");
        this.estado = EstadoCita.CANCELADA;
    }

    public void finalizar() {
        if (estado != EstadoCita.ACTIVA && estado != EstadoCita.PENDIENTE)
            throw new IllegalStateException("Solo se pueden finalizar citas activas o pendientes.");
        this.estado = EstadoCita.FINALIZADA;
    }

    public boolean estaActiva() {
        return estado == EstadoCita.ACTIVA;
    }

    public boolean estaPendiente() {
        return estado == EstadoCita.PENDIENTE;
    }
}
