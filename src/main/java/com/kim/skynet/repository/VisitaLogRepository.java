

package com.kim.skynet.repository;

import com.kim.skynet.model.VisitaLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VisitaLogRepository extends JpaRepository<VisitaLog, Long> {
    List<VisitaLog> findByVisitaId(Long visitaId);
    List<VisitaLog> findByRegistradoPorId(Long tecnicoId);
}
