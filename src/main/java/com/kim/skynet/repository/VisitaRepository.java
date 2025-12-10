package com.kim.skynet.repository;

import com.kim.skynet.model.Visita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface VisitaRepository extends JpaRepository<Visita, Long> {

    List<Visita> findByTecnicoIdAndFechaProgramada(Long tecnicoId, LocalDate fechaProgramada);

    List<Visita> findBySupervisorId(Long supervisorId);
    
    List<Visita> findByTecnicoId(Long tecnicoId);

    List<Visita> findByClienteId(Long clienteId);

    List<Visita> findByEstado(String estado);

    List<Visita> findByFechaProgramadaBetween(LocalDate inicio, LocalDate fin);

    List<Visita> findByTecnicoIdAndFechaProgramadaAndHoraProgramada(
            Long tecnicoId, LocalDate fechaProgramada, LocalTime horaProgramada);
    
    List<Visita> findByTecnicoSupervisorId(Long supervisorId);
    
    boolean existsByTecnicoIdAndFechaProgramadaAndHoraProgramada(
            Long tecnicoId, LocalDate fechaProgramada, LocalTime horaProgramada
    );
    
    
}