package com.hexa.citasmedicas.Dominio.Service;

import com.hexa.citasmedicas.Aplication.Ports.In.GestionarMedicoUseCase;
import com.hexa.citasmedicas.Aplication.Ports.Out.MedicoRepositoryPort;
import com.hexa.citasmedicas.Dominio.Model.Medico;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicoService implements GestionarMedicoUseCase {

    private final MedicoRepositoryPort medicoRepository;

    public MedicoService(MedicoRepositoryPort medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    @Override
    public Medico registrar(Medico medico) {
        return medicoRepository.guardar(medico);
    }

    @Override
    public List<Medico> listar() {
        return medicoRepository.listar();
    }

    @Override
    public List<Medico> listarPorEspecialidad(String especialidad) {
        return medicoRepository.listarPorEspecialidad(especialidad);
    }

    @Override
    public Medico obtenerPorId(Long id) {
        return medicoRepository.obtener(id)
                .orElseThrow(() -> new RuntimeException("Médico no encontrado"));
    }

    @Override
    public void eliminar(Long id) {
        medicoRepository.eliminar(id);
    }
}