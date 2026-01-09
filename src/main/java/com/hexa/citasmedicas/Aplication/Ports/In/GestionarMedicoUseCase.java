package com.hexa.citasmedicas.Aplication.Ports.In;

import com.hexa.citasmedicas.Dominio.Model.Medico;

import java.util.List;

public interface GestionarMedicoUseCase {
    Medico registrar(Medico medico);
    List<Medico> listar();
    List<Medico> listarPorEspecialidad( String especialidad);
    Medico obtenerPorId(Long id);
    void eliminar(Long id);
}
