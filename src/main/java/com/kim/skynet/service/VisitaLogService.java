
package com.kim.skynet.service;

import com.kim.skynet.model.Usuario;
import com.kim.skynet.model.Visita;
import com.kim.skynet.model.VisitaLog;
import com.kim.skynet.model.VisitaLog.TipoLog;
import com.kim.skynet.repository.VisitaLogRepository;
import com.kim.skynet.repository.VisitaRepository;
import org.springframework.stereotype.Service;


@Service
public class VisitaLogService {

    private final VisitaLogRepository visitaLogRepository;
    private final VisitaRepository visitaRepository;

    public VisitaLogService(VisitaLogRepository visitaLogRepository, VisitaRepository visitaRepository) {
        this.visitaLogRepository = visitaLogRepository;
        this.visitaRepository = visitaRepository;
    }

    public VisitaLog registrarLog(Long visitaId, TipoLog tipo, Usuario usuario,
                                  Double lat, Double lng, String direccion, String detalles_visita) {

        Visita visita = visitaRepository.findById(visitaId)
                .orElseThrow(() -> new RuntimeException("Visita no encontrada"));

        VisitaLog log = new VisitaLog();
        log.setVisita(visita);
        log.setTipo(tipo);
        log.setLatitud(lat);
        log.setLongitud(lng);
        log.setDireccion(direccion);
        log.setDetalles_visita(detalles_visita);
        log.setRegistradoPor(usuario);

        return visitaLogRepository.save(log);
    }
    
}
