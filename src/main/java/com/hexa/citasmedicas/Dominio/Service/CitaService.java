package com.hexa.citasmedicas.Dominio.Service;

import com.hexa.citasmedicas.Aplication.Ports.In.*;
import com.hexa.citasmedicas.Aplication.Ports.Out.CitaRepositoryPort;
import com.hexa.citasmedicas.Dominio.Enum.EstadoCita;
import com.hexa.citasmedicas.Dominio.Model.Cita;
import com.hexa.citasmedicas.Dominio.Validacion.ValidadorCitaUnicaPaciente;
import com.hexa.citasmedicas.Dominio.Validacion.ValidadorDisponibilidadMedico;
import com.hexa.citasmedicas.Dominio.Validacion.ValidadorFechaCita;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CitaService implements
        RegistrarCitaUseCase,
        CancelarCitaUseCase,
        FinalizarCitaUseCase,
        ReprogramarCitaUseCase,
        ListarCitasPorMedicoUseCase{
    private final CitaRepositoryPort citaRepository;
    private final NotificacionContext notificacionContext;
    private final ValidadorDisponibilidadMedico validadorMedico;
    private final ValidadorCitaUnicaPaciente validadorPaciente;
    private final ValidadorFechaCita validadorFecha;

    public CitaService(
            CitaRepositoryPort citaRepository,
            NotificacionContext notificacionContext,
            ValidadorDisponibilidadMedico validadorMedico,
            ValidadorCitaUnicaPaciente validadorPaciente,
            ValidadorFechaCita validadorFecha
    ) {
        this.citaRepository = citaRepository;
        this.notificacionContext = notificacionContext;
        this.validadorMedico = validadorMedico;
        this.validadorPaciente = validadorPaciente;
        this.validadorFecha = validadorFecha;
    }

    @Override
    public Cita registrar(Cita cita) {
        // 🔍 Validaciones de negocio
        validadorFecha.validar(cita);
        validadorMedico.validar(cita);
        validadorPaciente.validar(cita);

        cita.setEstado(EstadoCita.PENDIENTE);
        cita.setFechaCreacion(LocalDateTime.now());
        cita.setFechaActualizacion(LocalDateTime.now());
        Cita nueva = citaRepository.save(cita);

        // 🔔 Notificaciones
        notificacionContext.notificarCorreo(
                cita.getPaciente().getEmail(),
                "Cita registrada",
                "Tu cita con el Dr. " + cita.getMedico().getNombre() + " ha sido programada."
        );
        notificacionContext.notificarEvento(cita);

        return nueva;
    }

    @Override
    public void cancelar(Long id) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada con ID: " + id));

        cita.cancelar();
        cita.setFechaActualizacion(LocalDateTime.now());
        citaRepository.save(cita);

        notificacionContext.notificarCorreo(
                cita.getPaciente().getEmail(),
                "Cita Cancelada",
                "Tu cita ha sido cancelada correctamente."
        );
    }

    @Override
    public void finalizar(Long id) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada con ID: " + id));

        cita.finalizar();
        cita.setFechaActualizacion(LocalDateTime.now());
        citaRepository.save(cita);

        notificacionContext.notificarCorreo(
                cita.getPaciente().getEmail(),
                "Cita Finalizada",
                "Tu cita con el Dr. " + cita.getMedico().getNombre() + " ha sido marcada como finalizada."
        );
    }

    @Override
    public List<Cita> listarPorMedico(Long idMedico) {
        return citaRepository.findByMedicoId(idMedico).stream()
                .filter(c -> c.getMedico() != null && idMedico.equals(c.getMedico().getId()))
                .filter(c -> c.getEstado() == EstadoCita.PENDIENTE || c.getEstado() == EstadoCita.ACTIVA)
                .collect(Collectors.toList());
    }

    @Override
    public void reprogramar(Long id, LocalDateTime nuevaFecha) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada con ID: " + id));

        // Validar que la nueva fecha no sea en el pasado
        if (nuevaFecha.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("No se puede reprogramar una cita al pasado");
        }

        // Validar que la cita no esté cancelada o finalizada
        if (cita.getEstado() == EstadoCita.CANCELADA) {
            throw new IllegalStateException("No se puede reprogramar una cita cancelada");
        }

        if (cita.getEstado() == EstadoCita.FINALIZADA) {
            throw new IllegalStateException("No se puede reprogramar una cita finalizada");
        }

        cita.setFechaHora(nuevaFecha);
        cita.setFechaActualizacion(LocalDateTime.now());
        citaRepository.save(cita);

        notificacionContext.notificarCorreo(
                cita.getPaciente().getEmail(),
                "Cita Reprogramada",
                "Tu cita ha sido reprogramada para " + nuevaFecha
        );
    }

    private Cita obtenerCitaExistente(Long idCita) {
        return citaRepository.findById(idCita)
                .orElseThrow(() -> new IllegalStateException("Cita no encontrada con ID: " + idCita));
    }
}

