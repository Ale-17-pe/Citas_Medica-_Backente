package com.hexa.citasmedicas.Aplication.Ports.Out;

import com.hexa.citasmedicas.Dominio.Model.Medico;

import java.util.List;
import java.util.Optional;

public interface MedicoRepositoryPort {
    Medico guardar(Medico medico);
    Optional<Medico> obtener(Long id);
    List<Medico> listar();
    void eliminar(Long id);
    List<Medico> listarPorEspecialidad(String especialidad);
}
