package com.hexa.citasmedicas.Infraestructura.Repository.Repository;

import com.hexa.citasmedicas.Infraestructura.Repository.Entity.PacienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PacienteJpaRepository extends JpaRepository<PacienteEntity, Long> {
    Optional<PacienteEntity> findByEmail(String email);
    boolean existsByDni(String dni);
}
