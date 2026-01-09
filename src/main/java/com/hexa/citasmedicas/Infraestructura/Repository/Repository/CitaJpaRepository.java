package com.hexa.citasmedicas.Infraestructura.Repository.Repository;

import com.hexa.citasmedicas.Dominio.Enum.EstadoCita;
import com.hexa.citasmedicas.Infraestructura.Repository.Entity.CitaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CitaJpaRepository extends JpaRepository<CitaEntity, Long> {

    // 🔹 Listar citas por paciente
    @Query("SELECT c FROM CitaEntity c WHERE c.paciente.id = :pacienteId")
    List<CitaEntity> findByPacienteId(Long pacienteId);

    // 🔹 Listar citas por médico
    @Query("SELECT c FROM CitaEntity c WHERE c.medico.id = :medicoId")
    List<CitaEntity> findByMedicoId(Long medicoId);

    // 🔹 Listar citas por estado (pendiente, atendida, cancelada, etc.)
    List<CitaEntity> findByEstado(EstadoCita estado);

    // 🔹 Listar citas dentro de un rango de fechas
    @Query("SELECT c FROM CitaEntity c WHERE c.fechaHora BETWEEN :inicio AND :fin")
    List<CitaEntity> findByFechaHoraBetween(LocalDateTime inicio, LocalDateTime fin);
}
