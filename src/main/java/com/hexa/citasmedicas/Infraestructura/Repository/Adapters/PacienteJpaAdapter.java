package com.hexa.citasmedicas.Infraestructura.Repository.Adapters;

import com.hexa.citasmedicas.Aplication.Ports.Out.PacienteRepositoryPort;
import com.hexa.citasmedicas.Dominio.Model.Paciente;
import com.hexa.citasmedicas.Infraestructura.Repository.Entity.PacienteEntity;
import com.hexa.citasmedicas.Infraestructura.Repository.Repository.PacienteJpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PacienteJpaAdapter implements PacienteRepositoryPort {
    private final PacienteJpaRepository repository;

    public PacienteJpaAdapter(PacienteJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Paciente guardar(Paciente paciente) {
        System.out.println("💾 PACIENTE ADAPTER - Guardando paciente:");
        System.out.println("  - Nombre: " + paciente.getNombre());
        System.out.println("  - DNI: " + paciente.getDni());
        System.out.println("  - Email: " + paciente.getEmail());

        PacienteEntity entity = mapToEntity(paciente);
        System.out.println("  - DNI en entidad: " + entity.getDni());

        PacienteEntity savedEntity = repository.save(entity);
        System.out.println("✅ Paciente guardado con ID: " + savedEntity.getId());

        return mapToDomain(savedEntity);
    }


    @Override
    public Optional<Paciente> obtener(Long id) {
        return repository.findById(id).map(this::mapToDomain);
    }

    @Override
    public Optional<Paciente> obtenerPorEmail(String email) {
        return repository.findByEmail(email).map(this::mapToDomain);
    }

    @Override
    public List<Paciente> listar() {
        return repository.findAll().stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    private PacienteEntity mapToEntity(Paciente model) {
        if (model == null) return null;

        System.out.println("🔄 PACIENTE MAPTOENTITY:");
        System.out.println("  - DNI recibido: " + model.getDni());

        PacienteEntity entity = new PacienteEntity();
        entity.setId(model.getId());
        entity.setNombre(model.getNombre());
        entity.setApellido(model.getApellido());
        entity.setDni(model.getDni());  // ← Esto está correcto
        entity.setTelefono(model.getTelefono());
        entity.setEmail(model.getEmail());
        entity.setDireccion(model.getDireccion());
        entity.setEdad(model.getEdad());

        System.out.println("  - DNI asignado: " + entity.getDni());
        return entity;
    }

    private Paciente mapToDomain(PacienteEntity entity) {
        if (entity == null) return null;
        return Paciente.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .apellido(entity.getApellido())
                .dni(entity.getDni())
                .telefono(entity.getTelefono())
                .email(entity.getEmail())
                .direccion(entity.getDireccion())
                .edad(entity.getEdad())
                .build();
    }


}
