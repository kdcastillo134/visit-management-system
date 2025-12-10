
package com.kim.skynet.controller;

import com.kim.skynet.model.Reporte;
import com.kim.skynet.model.Usuario;
import com.kim.skynet.model.Visita;
import com.kim.skynet.model.VisitaLog.TipoLog;
import com.kim.skynet.service.EmailService;
import com.kim.skynet.service.UsuarioService;
import com.kim.skynet.service.VisitaService;
import com.kim.skynet.service.ReporteService;
import com.kim.skynet.service.VisitaLogService;
import java.io.File;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@Controller
@RequestMapping("/visitas-tecnicos")
public class VisitasTecnicoController {
    
    @Autowired
    private UsuarioService usuarioService;
    
    @Autowired
    private VisitaService visitaService;
    
    @Autowired
    private VisitaLogService visitaLogService;

    @Autowired
    private ReporteService reporteService;
    
    @Autowired
    EmailService emailService;
        
    @Value("${google.maps.api.key}")
    private String googleMapsApiKey;
    
    
    public VisitasTecnicoController(UsuarioService usuarioService,
                                    VisitaService visitaService,
                                    VisitaLogService visitaLogService) {
        this.usuarioService = usuarioService;
        this.visitaService = visitaService;
        this.visitaLogService = visitaLogService;
    }

    // Mostrar todas las visitas asignadas al técnico
    @GetMapping
    public String listarVisitasTecnico(Model model, Principal principal) {
        Usuario tecnico = usuarioService.obtenerPorCorreo(principal.getName());
        List<Visita> visitas = visitaService.obtenerPorTecnico(tecnico.getId());
        model.addAttribute("visitas", visitas);
        model.addAttribute("visitaLogService", visitaLogService);
        model.addAttribute("apiKey", googleMapsApiKey);
        return "visita/visita_tecnico";
    }

    // Check-in
    @PostMapping("/checkin/{visitaId}")
    @ResponseBody
    public String checkIn(@PathVariable Long visitaId,
                          @RequestParam Double lat,
                          @RequestParam Double lng,
                          @RequestParam String direccion,
                          @RequestParam String detalles_visita,
                          Principal principal) {

        Usuario tecnico = usuarioService.obtenerPorCorreo(principal.getName());
        visitaLogService.registrarLog(visitaId, TipoLog.CHECKIN, tecnico, lat, lng, direccion, detalles_visita);

        visitaService.cambiarEstado(visitaId, "En progreso");
        
        return "ok";
    }

    // Check-out
    @PostMapping("/checkout/{visitaId}")
    @ResponseBody
    public String checkOut(@PathVariable Long visitaId,
                           @RequestParam Double lat,
                           @RequestParam Double lng,
                           @RequestParam String direccion,
                           @RequestParam String detalles_visita,
                           @RequestParam(required = false) String observaciones,
                           Principal principal) {

        Usuario tecnico = usuarioService.obtenerPorCorreo(principal.getName());
        visitaLogService.registrarLog(visitaId, TipoLog.CHECKOUT, tecnico, lat, lng, direccion, detalles_visita);
        
        visitaService.cambiarEstado(visitaId, "Completada");
        
        Visita visita = visitaService.obtenerPorIdOrThrow(visitaId);
        reporteService.guardarReporte(visita, tecnico, observaciones);
        
        
        return "ok";
    }
    
    @GetMapping("/reportes/{visitaId}/ver")
    @ResponseBody
    public ResponseEntity<byte[]> verReporte(@PathVariable Long visitaId) {
        try {
           
            Visita visita = visitaService.obtenerPorIdOrThrow(visitaId);

            Optional<Reporte> optionalReporte = reporteService.buscarPorVisita(visita);
            if (optionalReporte.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            Reporte reporte = optionalReporte.get();

            byte[] pdfBytes = reporteService.generarPdfVisita(visita, reporte.getObservaciones());

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=" + reporte.getNombrePdf())
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdfBytes);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).build();
        }
    }
    
    @PostMapping("/enviar-correo/{visitaId}")
    @ResponseBody
    public String enviarCorreoVisita(@PathVariable Long visitaId) {

        try {
            Visita visita = visitaService.obtenerPorIdOrThrow(visitaId);
            String correoCliente = visita.getCliente().getCorreo();

            String asunto = "Notificación de visita completada";
            String mensaje = "<h2>Hola " + visita.getCliente().getNombre() + "</h2>"
                    + "<p>Se ha completado la visita programada.</p>"
                    + "<p>Fecha: " + visita.getFechaProgramada() + "</p>"
                    + "<p>Hora: " + visita.getHoraProgramada() + "</p>"
                    + "<p>Gracias por preferirnos.</p>";

            emailService.enviarCorreo(correoCliente, asunto, mensaje);

            return "ok";

        } catch (Exception e) {
            e.printStackTrace();
            return "error: " + e.getMessage();
        }
    }
    
    @PostMapping("/enviar-reporte/{visitaId}")
    @ResponseBody
    public String enviarReporte(@PathVariable Long visitaId) {
        try {
            Visita visita = visitaService.obtenerPorIdOrThrow(visitaId);

            Optional<Reporte> optionalReporte = reporteService.buscarPorVisita(visita);

            if (optionalReporte.isEmpty()) {
                return "error: No existe un reporte para esta visita";
            }

            Reporte reporte = optionalReporte.get();

            File pdfFile = reporteService.generarYGuardarPdf(
                    visita,
                    reporte.getObservaciones(),
                    reporte.getNombrePdf()
            );

            String asunto = "Reporte de visita #" + visita.getId();
            String cuerpo = "<h1>Reporte de visita completada</h1>"
                    + "<p>Hola " + visita.getCliente().getNombre() + ", adjuntamos el reporte.</p>";

            emailService.enviarCorreoConAdjunto(
                    visita.getCliente().getCorreo(),
                    asunto,
                    cuerpo,
                    pdfFile
            );
            
             reporteService.marcarEnviado(reporte.getId());

            return "ok";

        } catch (Exception e) {
            e.printStackTrace();
            return "error: " + e.getMessage();
        }
    }

}
