package com.hexa.citasmedicas.Infraestructura.Repository.Adapters;

import com.hexa.citasmedicas.Aplication.Ports.Out.CitaRepositoryPort;
import com.hexa.citasmedicas.Dominio.Enum.EstadoCita;
import com.hexa.citasmedicas.Dominio.Model.Cita;
import com.hexa.citasmedicas.Dominio.Model.Medico;
import com.hexa.citasmedicas.Dominio.Model.Paciente;
import com.hexa.citasmedicas.Infraestructura.Repository.Entity.CitaEntity;
import com.hexa.citasmedicas.Infraestructura.Repository.Repository.CitaJpaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CitaJpaAdapter implements CitaRepositoryPort {

    private final CitaJpaRepository repository;

    public CitaJpaAdapter(CitaJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Cita save(Cita cita) {
        CitaEntity entity = mapToEntity(cita);
        return mapToDomain(repository.save(entity));
    }

    @Override
    public Optional<Cita> findById(Long id) {
        return repository.findById(id).map(this::mapToDomain);
    }

    @Override
    public List<Cita> listar() {
        return repository.findAll().stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    // ✅ Listar citas por paciente
    @Override
    public List<Cita> findByPacienteId(Long pacienteId) {
        return repository.findByPacienteId(pacienteId).stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    // ✅ Listar citas por médico
    @Override
    public List<Cita> findByMedicoId(Long medicoId) {
        return repository.findByMedicoId(medicoId).stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    // ✅ Listar citas por estado (Ej: PENDIENTE, ATENDIDA)
    @Override
    public List<Cita> listarPorEstado(EstadoCita estado) {
        return repository.findByEstado(estado).stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    // ✅ Listar citas dentro de un rango de fechas
    @Override
    public List<Cita> listarPorRangoDeFechas(LocalDateTime inicio, LocalDateTime fin) {
        return repository.findByFechaHoraBetween(inicio, fin).stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    // 🔁 Mapeadores
    private CitaEntity mapToEntity(Cita model) {
        if (model == null) return null;
        return CitaEntity.builder()
                .id(model.getId())
                .fechaHora(model.getFechaHora())
                .motivo(model.getMotivo())
                .estado(model.getEstado())
                .observaciones(model.getObservaciones())
                .fechaCreacion(model.getFechaCreacion())
                .fechaActualizacion(model.getFechaActualizacion())
                .paciente(model.getPaciente() != null ?
                        new com.hexa.citasmedicas.Infraestructura.Repository.Entity.PacienteEntity() : null)
                .medico(model.getMedico() != null ?
                        new com.hexa.citasmedicas.Infraestructura.Repository.Entity.MedicoEntity() : null)
                .build();
    }

    private Cita mapToDomain(CitaEntity entity) {
        if (entity == null) return null;
        return Cita.builder()
                .id(entity.getId())
                .fechaHora(entity.getFechaHora())
                .motivo(entity.getMotivo())
                .estado(entity.getEstado())
                .observaciones(entity.getObservaciones())
                .fechaCreacion(entity.getFechaCreacion())
                .fechaActualizacion(entity.getFechaActualizacion())
                .paciente(Paciente.builder()
                        .id(entity.getPaciente().getId())
                        .nombre(entity.getPaciente().getNombre())
                        .apellido(entity.getPaciente().getApellido())
                        .dni(entity.getPaciente().getDni())
                        .telefono(entity.getPaciente().getTelefono())
                        .direccion(entity.getPaciente().getDireccion())
                        .email(entity.getPaciente().getEmail())
                        .edad(entity.getPaciente().getEdad())
                        .build())
                .medico(Medico.builder()
                        .id(entity.getMedico().getId())
                        .nombre(entity.getMedico().getNombre())
                        .apellido(entity.getMedico().getApellido())
                        .especialidad(entity.getMedico().getEspecialidad())
                        .telefono(entity.getMedico().getTelefono())
                        .email(entity.getMedico().getEmail())
                        .cmp(entity.getMedico().getCmp())
                        .horarioAtencion(entity.getMedico().getHorarioAtencion())
                        .build())
                .build();
    }
}
