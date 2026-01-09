package com.hexa.citasmedicas.Aplication.Ports.Out;

import com.hexa.citasmedicas.Dominio.Model.Paciente;

import java.util.List;
import java.util.Optional;

public interface PacienteRepositoryPort {
    Paciente guardar(Paciente paciente);
    Optional<Paciente> obtener(Long id);

    Optional<Paciente> obtenerPorEmail(String email);

    List<Paciente> listar();
    void eliminar(Long id);
}
