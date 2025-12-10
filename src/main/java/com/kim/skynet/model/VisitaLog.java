package com.kim.skynet.model;

/**
 *
 * @author Kim
 */
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "visita_log")
public class VisitaLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "visita_id", nullable = false)
    private Visita visita;

 
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoLog tipo;

    private Double latitud;
    private Double longitud;
    
    @Column(length = 255)
    private String direccion;
    
    @Column(length = 255)
    private String detalles_visita;
    
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario registradoPor;

    @Column(columnDefinition = "DATETIME")
    private LocalDateTime timestamp = LocalDateTime.now();

    @PrePersist
    public void prePersist() {
        this.timestamp = LocalDateTime.now();
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Visita getVisita() { return visita; }
    public void setVisita(Visita visita) { this.visita = visita; }

    public TipoLog getTipo() { return tipo; }
    public void setTipo(TipoLog tipo) { this.tipo = tipo; }

    public Double getLatitud() { return latitud; }
    public void setLatitud(Double latitud) { this.latitud = latitud; }

    public Double getLongitud() { return longitud; }
    public void setLongitud(Double longitud) { this.longitud = longitud; }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDetalles_visita() {
        return detalles_visita;
    }

    public void setDetalles_visita(String detalles_visita) {
        this.detalles_visita = detalles_visita;
    }
    
    public Usuario getRegistradoPor() { return registradoPor; }
    public void setRegistradoPor(Usuario registradoPor) { this.registradoPor = registradoPor; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    // Enum para tipo de log
    public enum TipoLog {
        CHECKIN,
        CHECKOUT
    }

}
