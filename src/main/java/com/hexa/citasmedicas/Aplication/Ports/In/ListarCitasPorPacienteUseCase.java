package com.hexa.citasmedicas.Aplication.Ports.In;

import com.hexa.citasmedicas.Dominio.Model.Cita;

import java.util.List;

public interface ListarCitasPorPacienteUseCase {
    List<Cita> listarPorPaciente(Long pacienteId);
}
