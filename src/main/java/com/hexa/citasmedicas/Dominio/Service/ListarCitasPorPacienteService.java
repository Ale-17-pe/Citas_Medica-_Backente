package com.hexa.citasmedicas.Dominio.Service;

import com.hexa.citasmedicas.Aplication.Ports.Out.CitaRepositoryPort;
import com.hexa.citasmedicas.Aplication.Ports.Out.ListarCitasPorPacienteUseCase;
import com.hexa.citasmedicas.Dominio.Model.Cita;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarCitasPorPacienteService implements ListarCitasPorPacienteUseCase {
    private final CitaRepositoryPort citaRepository;

    public ListarCitasPorPacienteService(CitaRepositoryPort citaRepository) {
        this.citaRepository = citaRepository;
    }

    @Override
    public List<Cita> listarPorPaciente(Long pacienteId) {
        return citaRepository.findByPacienteId(pacienteId);
    }
}

