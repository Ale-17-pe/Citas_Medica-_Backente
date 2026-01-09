package com.hexa.citasmedicas.Dominio.Service;

import com.hexa.citasmedicas.Aplication.Ports.In.GestionarPacienteUseCase;
import com.hexa.citasmedicas.Aplication.Ports.Out.PacienteRepositoryPort;
import com.hexa.citasmedicas.Dominio.Model.Paciente;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService implements GestionarPacienteUseCase {

    private final PacienteRepositoryPort pacienteRepository;

    public PacienteService(PacienteRepositoryPort pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    @Override
    public Paciente registrar(Paciente paciente) {
        return pacienteRepository.guardar(paciente);
    }

    @Override
    public List<Paciente> listar() {
        return pacienteRepository.listar();
    }

    @Override
    public Paciente obtenerPorId(Long id) {
        return pacienteRepository.obtener(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
    }

    @Override
    public void eliminar(Long id) {
        pacienteRepository.eliminar(id);
    }

    @Override
    public Paciente actualizar(Long id, Paciente nuevosDatos) {
        Paciente paciente = obtenerPorId(id);

        paciente.setNombre(nuevosDatos.getNombre());
        paciente.setApellido(nuevosDatos.getApellido());
        paciente.setDni(nuevosDatos.getDni());
        paciente.setTelefono(nuevosDatos.getTelefono());
        paciente.setDireccion(nuevosDatos.getDireccion());
        paciente.setEdad(nuevosDatos.getEdad());

        return pacienteRepository.guardar(paciente);
    }

    @Override
    public Paciente obtenerPorEmail(String email) {
        return pacienteRepository.obtenerPorEmail(email).orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
    }


    @Override
    public Paciente actualizarPorEmail(String email, Paciente datosActualizados) {
        Paciente existente = obtenerPorEmail(email);

        existente.setNombre(datosActualizados.getNombre());
        existente.setTelefono(datosActualizados.getTelefono());
        existente.setDireccion(datosActualizados.getDireccion());
        existente.setEdad(datosActualizados.getEdad());

        return pacienteRepository.guardar(existente);
    }
}