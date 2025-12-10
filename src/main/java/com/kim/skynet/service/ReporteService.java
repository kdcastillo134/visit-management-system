
package com.kim.skynet.service;

import com.kim.skynet.model.Reporte;
import com.kim.skynet.model.Usuario;
import com.kim.skynet.model.Visita;
import com.kim.skynet.repository.ReporteRepository;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class ReporteService {
       @Autowired
    private ReporteRepository reporteRepository;

    /**
     * Genera un PDF con los datos básicos de la visita
     */
    public byte[] generarPdfVisita(Visita visita, String observaciones) throws Exception {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        Document document = new Document();
        PdfWriter.getInstance(document, baos);

        document.open();

        Font titulo = new Font(Font.HELVETICA, 16, Font.BOLD);
        Font normal = new Font(Font.HELVETICA, 12);

        document.add(new Paragraph("REPORTE DE VISITA TÉCNICA", titulo));
        document.add(new Paragraph("\n"));

        document.add(new Paragraph("Skynet S.A., ", normal));
        document.add(new Paragraph("Dirección: " + visita.getCliente().getDireccion(), normal));
        document.add(new Paragraph("Fecha de Visita: " + visita.getFechaProgramada(), normal));
        document.add(new Paragraph("Supervisor: " + visita.getSupervisor().getNombre(), normal));
        document.add(new Paragraph("Técnico: " + visita.getTecnico().getNombre(), normal));
        document.add(new Paragraph("\n"));

        document.add(new Paragraph("DETALLE DE LA VISITA:", titulo));
        //document.add(new Paragraph(visita.getDescripcion(), normal));
        document.add(new Paragraph("\n"));

        if (observaciones != null && !observaciones.isBlank()) {
            document.add(new Paragraph("OBSERVACIONES ADICIONALES:", titulo));
            document.add(new Paragraph(visita.getObservacionesSupervisor(), normal));
        }

        document.close();
        return baos.toByteArray();
    }

    public Reporte guardarReporte(Visita visita, Usuario usuario, String observaciones) {

         Optional<Reporte> existente = reporteRepository.findByVisita(visita);
        if (existente.isPresent()) {
            return existente.get();
        }

        String nombrePdf = "Reporte_Visita_" + visita.getId() + ".pdf";

        Reporte reporte = new Reporte(
                visita,
                observaciones,
                usuario,
                nombrePdf
        );

        return reporteRepository.save(reporte);
    }
    
    public Optional<Reporte> buscarPorVisita(Visita visita) {
    return reporteRepository.findByVisita(visita);
    }
    
    public File generarYGuardarPdf(Visita visita, String observaciones, String nombrePdf) throws Exception {

    String rutaCarpeta = "src/main/resources/reportes/";
    File carpeta = new File(rutaCarpeta);

    if (!carpeta.exists()) {
        carpeta.mkdirs();
    }

    File archivoPdf = new File(rutaCarpeta + nombrePdf);

    // Generar PDF en byte[]
    byte[] pdfBytes = generarPdfVisita(visita, observaciones);

    // Guardar en disco
    try (FileOutputStream fos = new FileOutputStream(archivoPdf)) {
        fos.write(pdfBytes);
    }

    return archivoPdf;
}
     
    public void marcarEnviado(Long reporteId) {
        reporteRepository.findById(reporteId).ifPresent(r -> {
            r.setEnviadoEmail(true);
            reporteRepository.save(r);
        });
    }
}
