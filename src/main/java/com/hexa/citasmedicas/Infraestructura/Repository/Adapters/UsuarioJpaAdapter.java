package com.hexa.citasmedicas.Infraestructura.Repository.Adapters;

import com.hexa.citasmedicas.Aplication.Ports.Out.UsuarioRepositoryPort;
import com.hexa.citasmedicas.Dominio.Enum.Role;
import com.hexa.citasmedicas.Dominio.Model.Paciente;
import com.hexa.citasmedicas.Dominio.Model.Usuario;
import com.hexa.citasmedicas.Infraestructura.Repository.Entity.UsuarioEntity;
import com.hexa.citasmedicas.Infraestructura.Repository.Repository.UsuarioJpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UsuarioJpaAdapter implements UsuarioRepositoryPort {

    private final UsuarioJpaRepository repository;

    public UsuarioJpaAdapter(UsuarioJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        UsuarioEntity entity = mapToEntity(usuario);
        return mapToDomain(repository.save(entity));
    }

    @Override
    public Optional<Usuario> obtenerPorEmail(String email) {
        System.out.println("🔍 Buscando usuario por email: " + email);
        Optional<UsuarioEntity> entity = repository.findByEmail(email);

        if (entity.isPresent()) {
            UsuarioEntity usuarioEntity = entity.get();
            System.out.println("✅ Usuario encontrado en BD:");
            System.out.println("  - ID: " + usuarioEntity.getId());
            System.out.println("  - Role: " + usuarioEntity.getRole());
            System.out.println("  - Paciente: " + (usuarioEntity.getPaciente() != null ? "SÍ" : "NO"));
            if (usuarioEntity.getPaciente() != null) {
                System.out.println("  - Paciente ID: " + usuarioEntity.getPaciente().getId());
            }
        }

        return entity.map(this::mapToDomain);
    }

    @Override
    public Optional<Usuario> obtenerPorId(Long id) {
        return repository.findById(id).map(this::mapToDomain);
    }

    @Override
    public List<Usuario> listar() {
        return repository.findAll()
                .stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    private UsuarioEntity mapToEntity(Usuario model) {
        if (model == null) return null;

        // Agrega logs para debug
        System.out.println("🔄 MAPTOENTITY - Mapeando Usuario a UsuarioEntity:");
        System.out.println("  - DNI en modelo: " + model.getDni());
        System.out.println("  - Nombre: " + model.getNombre());
        System.out.println("  - Email: " + model.getEmail());
        System.out.println("  - Role: " + model.getRole());

        UsuarioEntity entity = UsuarioEntity.builder()
                .id(model.getId())
                .nombre(model.getNombre())
                .dni(model.getDni())  // ← ¡ESTA ES LA LÍNEA QUE FALTA!
                .email(model.getEmail())
                .password(model.getPassword())
                .role(model.getRole() != null ? model.getRole() : Role.PACIENTE)
                .activo(model.isActivo())
                .build();

        System.out.println("✅ DNI en entidad: " + entity.getDni());
        return entity;
    }

    private Usuario mapToDomain(UsuarioEntity entity) {
        if (entity == null) return null;

        System.out.println("🔄 MAPTODOMAIN - Mapeando UsuarioEntity a Usuario:");
        System.out.println("  - Paciente en entidad: " + (entity.getPaciente() != null ? "SÍ" : "NO"));
        if (entity.getPaciente() != null) {
            System.out.println("  - Paciente ID: " + entity.getPaciente().getId());
        }

        // Mapear el paciente si existe
        Paciente paciente = null;
        if (entity.getPaciente() != null) {
            paciente = Paciente.builder()
                    .id(entity.getPaciente().getId())
                    .nombre(entity.getPaciente().getNombre())
                    .dni(entity.getPaciente().getDni())
                    .email(entity.getPaciente().getEmail())
                    // agregar otros campos del paciente si es necesario
                    .build();
        }

        return Usuario.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .dni(entity.getDni())
                .email(entity.getEmail())
                .password(entity.getPassword())
                .role(entity.getRole())
                .activo(entity.isActivo())
                .paciente(paciente)  // ← Esto es importante!
                .build();
    }

}
