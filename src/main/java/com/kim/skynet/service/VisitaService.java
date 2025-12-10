
package com.kim.skynet.service;

import com.kim.skynet.model.Tecnico;
import com.kim.skynet.model.Visita;
import com.kim.skynet.repository.VisitaRepository;
import java.time.DayOfWeek;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class VisitaService {
   @Autowired
    private VisitaRepository visitaRepository;
   @Autowired
    private TecnicoService tecnicoService;

    // Obtener todas las visitas
    public List<Visita> listarVisitas() {
        return visitaRepository.findAll();
    }

    // Obtener una visita específica
    public Optional<Visita> obtenerPorId(Long id) {
        return visitaRepository.findById(id);
    }
    
    // Obtener visita o lanzar excepción si no existe
    public Visita obtenerPorIdOrThrow(Long id) {
        return visitaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visita no encontrada"));
    }

    // Obtener visitas de un supervisor (tablero)
    public List<Visita> obtenerPorSupervisor(Long supervisorId) {
        return visitaRepository.findBySupervisorId(supervisorId);
    }
    
    public List<Visita> obtenerPorTecnico(Long tecnicoId) {
    return visitaRepository.findByTecnicoId(tecnicoId);
    }
    
    // Método para listar visitas de los técnicos asignados a un supervisor
    public List<Visita> listarVisitasPorSupervisor(Long supervisorId) {
        // 1. Obtener técnicos asignados al supervisor
        List<Tecnico> tecnicos = tecnicoService.listarTecnicosPorSupervisor(supervisorId);

        // 2. Para cada técnico, obtener sus visitas y agregarlas a la lista final
        List<Visita> visitasAsignadas = new ArrayList<>();
        for (Tecnico t : tecnicos) {
            List<Visita> visitasTecnico = visitaRepository.findByTecnicoId(t.getId());
            visitasAsignadas.addAll(visitasTecnico);
        }

        return visitasAsignadas;
    }

    // Obtener visitas de un técnico (para vista “Visitas de hoy”)
    public List<Visita> obtenerPorTecnicoYFecha(Long tecnicoId, LocalDate fecha) {
        return visitaRepository.findByTecnicoIdAndFechaProgramada(tecnicoId, fecha);
    }

    // Crear nueva visita (planificación del supervisor)
    public Visita crearVisita(Visita visita) {

        // Validar disponibilidad del técnico
        if (visita.getTecnico() != null && visita.getFechaProgramada() != null && visita.getHoraProgramada() != null) {
            List<Visita> existentes = visitaRepository.findByTecnicoIdAndFechaProgramadaAndHoraProgramada(
                    visita.getTecnico().getId(),
                    visita.getFechaProgramada(),
                    visita.getHoraProgramada()
            );

            if (existentes != null && !existentes.isEmpty()) {
                throw new RuntimeException("El técnico ya tiene una visita programada en ese horario.");
            }
        }
        
        validarHorario(visita);
        validarDisponibilidadTecnico(visita);
        visita.setEstado("Pendiente");
        return visitaRepository.save(visita);
    }

    // Actualizar una visita existente
    public Visita actualizarVisita(Visita visita) {
        
        validarHorario(visita);
        validarDisponibilidadTecnico(visita);
        return visitaRepository.save(visita);
    }

    // Cambiar estado de una visita
    public Visita cambiarEstado(Long id, String nuevoEstado) {
        Visita v = visitaRepository.findById(id).orElseThrow(() -> new RuntimeException("Visita no encontrada."));
        v.setEstado(nuevoEstado);
        return visitaRepository.save(v);
    }

    // Eliminar una visita
    public void eliminarVisita(Long id) {
        if (visitaRepository.existsById(id)) {
            visitaRepository.deleteById(id);
        } else {
            throw new RuntimeException("No se encontró la visita a eliminar.");
        }
    }
    
        private void validarHorario(Visita visita) {

            LocalDate fecha = visita.getFechaProgramada();
            LocalTime hora = visita.getHoraProgramada();

            // Validar día
            DayOfWeek dia = fecha.getDayOfWeek();
            if (dia == DayOfWeek.SATURDAY || dia == DayOfWeek.SUNDAY) {
                throw new RuntimeException("Solo puede agendar de lunes a viernes.");
            }

            // Validar rango de 8:00 a 16:00
            LocalTime inicio = LocalTime.of(8, 0);
            LocalTime fin = LocalTime.of(16, 0);

            if (hora.isBefore(inicio) || hora.isAfter(fin)) {
                throw new RuntimeException("El horario permitido es de 8:00 a 16:00.");
            }
        }
        
           private void validarDisponibilidadTecnico(Visita visita) {

            Long tecnicoId = visita.getTecnico().getId();
            LocalDate fecha = visita.getFechaProgramada();
            LocalTime hora = visita.getHoraProgramada();

            // Buscar si YA existe una visita con ese técnico, fecha y hora
            boolean ocupado = visitaRepository
                    .existsByTecnicoIdAndFechaProgramadaAndHoraProgramada(
                            tecnicoId, fecha, hora);

            if (ocupado) {
                throw new RuntimeException("El técnico ya tiene una visita agendada en ese horario.");
            }
           }
           
}
