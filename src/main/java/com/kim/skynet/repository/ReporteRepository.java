
package com.kim.skynet.repository;

import com.kim.skynet.model.Reporte;
import com.kim.skynet.model.Visita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ReporteRepository extends JpaRepository<Reporte, Long> {

    // Buscar reporte por visita
    Optional<Reporte> findByVisita(Visita visita);

    // Verificar si ya existe un reporte para una visita (tu tabla tiene UNIQUE(visita_id))
    boolean existsByVisita(Visita visita);
}
