
package com.kim.skynet.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reporte")
public class Reporte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "visita_id", nullable = false)
    private Visita visita;

    @Column(name = "fecha_generacion")
    private LocalDateTime fechaGeneracion;

    @Column(columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "nombre_pdf")
    private String nombrePdf;

    @Column(name = "enviado_email")
    private Boolean enviadoEmail = false;

    @ManyToOne
    @JoinColumn(name = "generado_por")
    private Usuario generadoPor;
    
        public Reporte() {}

    public Reporte(Visita visita, String observaciones, Usuario generadoPor, String nombrePdf) {
        this.visita = visita;
        this.observaciones = observaciones;
        this.generadoPor = generadoPor;
        this.nombrePdf = nombrePdf;
        this.fechaGeneracion = LocalDateTime.now();
        this.enviadoEmail = false;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Visita getVisita() { return visita; }
    public void setVisita(Visita visita) { this.visita = visita; }

    public LocalDateTime getFechaGeneracion() { return fechaGeneracion; }
    public void setFechaGeneracion(LocalDateTime fechaGeneracion) { this.fechaGeneracion = fechaGeneracion; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public String getNombrePdf() { return nombrePdf; }
    public void setNombrePdf(String nombrePdf) { this.nombrePdf = nombrePdf; }

    public Boolean getEnviadoEmail() { return enviadoEmail; }
    public void setEnviadoEmail(Boolean enviadoEmail) { this.enviadoEmail = enviadoEmail; }

    public Usuario getGeneradoPor() { return generadoPor; }
    public void setGeneradoPor(Usuario generadoPor) { this.generadoPor = generadoPor; }
}
