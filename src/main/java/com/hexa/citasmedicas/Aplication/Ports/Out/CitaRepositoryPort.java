package com.hexa.citasmedicas.Aplication.Ports.Out;

import com.hexa.citasmedicas.Dominio.Enum.EstadoCita;
import com.hexa.citasmedicas.Dominio.Model.Cita;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface CitaRepositoryPort {
    Cita save(Cita cita);
    Optional<Cita> findById(Long id);
    List<Cita> listar();
    void deleteById(Long id);
    List<Cita> findByPacienteId(Long pacienteId);
    List<Cita> findByMedicoId(Long medicoId);
    List<Cita> listarPorEstado(EstadoCita estado);
    List<Cita> listarPorRangoDeFechas(LocalDateTime inicio, LocalDateTime fin);
}
