package com.hexa.citasmedicas.Aplication.Ports.Out;

import com.hexa.citasmedicas.Dominio.Model.Cita;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ListarCitasPorPacienteUseCase {
    List<Cita> listarPorPaciente(Long pacienteId);
}
