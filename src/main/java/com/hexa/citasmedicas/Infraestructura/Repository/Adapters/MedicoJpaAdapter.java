package com.hexa.citasmedicas.Infraestructura.Repository.Adapters;

import com.hexa.citasmedicas.Aplication.Ports.Out.MedicoRepositoryPort;
import com.hexa.citasmedicas.Dominio.Model.Medico;
import com.hexa.citasmedicas.Infraestructura.Repository.Entity.MedicoEntity;
import com.hexa.citasmedicas.Infraestructura.Repository.Repository.MedicoJpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MedicoJpaAdapter implements MedicoRepositoryPort {

    private final MedicoJpaRepository repository;

    public MedicoJpaAdapter(MedicoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Medico guardar(Medico medico) {
        MedicoEntity entity = mapToEntity(medico);
        return mapToDomain(repository.save(entity));
    }

    @Override
    public Optional<Medico> obtener(Long id) {
        return repository.findById(id).map(this::mapToDomain);
    }

    @Override
    public List<Medico> listar() {
        return repository.findAll().stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    //Falta definir
    @Override
    public List<Medico> listarPorEspecialidad(String especialidad) {
        return List.of();
    }

    // 🔁 Mapeadores
    private MedicoEntity mapToEntity(Medico model) {
        if (model == null) return null;
        return MedicoEntity.builder()
                .id(model.getId())
                .nombre(model.getNombre())
                .apellido(model.getApellido())
                .especialidad(model.getEspecialidad())
                .telefono(model.getTelefono())
                .email(model.getEmail())
                .cmp(model.getCmp())
                .horarioAtencion(model.getHorarioAtencion())
                .build();
    }

    private Medico mapToDomain(MedicoEntity entity) {
        if (entity == null) return null;
        return Medico.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .apellido(entity.getApellido())
                .especialidad(entity.getEspecialidad())
                .telefono(entity.getTelefono())
                .email(entity.getEmail())
                .cmp(entity.getCmp())
                .horarioAtencion(entity.getHorarioAtencion())
                .build();
    }
}
