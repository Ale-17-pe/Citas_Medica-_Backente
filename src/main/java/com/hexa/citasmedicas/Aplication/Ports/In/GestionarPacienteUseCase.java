package com.hexa.citasmedicas.Aplication.Ports.In;

import com.hexa.citasmedicas.Dominio.Model.Paciente;

import java.util.List;

public interface GestionarPacienteUseCase {
    Paciente registrar(Paciente paciente);
    List<Paciente> listar();
    Paciente obtenerPorId(Long id);
    void eliminar(Long id);
    Paciente actualizar(Long id, Paciente nuevosDatos);

    // 🔹 Nuevo: actualizar perfil por email
    Paciente obtenerPorEmail(String email);
    Paciente actualizarPorEmail(String email, Paciente datosActualizados);
}
