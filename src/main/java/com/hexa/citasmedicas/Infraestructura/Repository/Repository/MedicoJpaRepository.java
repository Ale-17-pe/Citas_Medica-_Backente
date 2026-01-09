package com.hexa.citasmedicas.Infraestructura.Repository.Repository;

import com.hexa.citasmedicas.Infraestructura.Repository.Entity.MedicoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicoJpaRepository extends JpaRepository<MedicoEntity, Long> {
    List<MedicoEntity> findByEspecialidad(String especialidad);
}
