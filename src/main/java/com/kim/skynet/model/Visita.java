
package com.kim.skynet.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "visita")

public class Visita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "supervisor_id")
    private Usuario supervisor;

    @ManyToOne
    @JoinColumn(name = "tecnico_id")
    private Usuario tecnico;

    @Column(name = "fecha_programada")
    private LocalDate fechaProgramada;

    @Column(name = "hora_programada")
    private LocalTime horaProgramada;

    @Column(length = 30)
    private String estado = "Pendiente";

    @Column(name = "observaciones_supervisor", columnDefinition = "TEXT")
    private String observacionesSupervisor;
    
    //constructores
    public Visita() {}

    public Visita(Long id, Cliente cliente, Usuario supervisor, Usuario tecnico, LocalDate fechaProgramada, LocalTime horaProgramada, String observacionesSupervisor) {
        this.id = id;
        this.cliente = cliente;
        this.supervisor = supervisor;
        this.tecnico = tecnico;
        this.fechaProgramada = fechaProgramada;
        this.horaProgramada = horaProgramada;
        this.observacionesSupervisor = observacionesSupervisor;
    }
    
    //getters y setters
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public Cliente getCliente() {return cliente;}
    public void setCliente(Cliente cliente) {this.cliente = cliente;}

    public Usuario getSupervisor() {return supervisor;}
    public void setSupervisor(Usuario supervisor) {this.supervisor = supervisor;}

    public Usuario getTecnico() {return tecnico;}
    public void setTecnico(Usuario tecnico) {this.tecnico = tecnico;}

    public LocalDate getFechaProgramada() {return fechaProgramada;}
    public void setFechaProgramada(LocalDate fechaProgramada) {this.fechaProgramada = fechaProgramada;}

    public LocalTime getHoraProgramada() {return horaProgramada;}
    public void setHoraProgramada(LocalTime horaProgramada) {this.horaProgramada = horaProgramada;}

    public String getEstado() {return estado;}
    public void setEstado(String estado) {this.estado = estado;}

    public String getObservacionesSupervisor() {return observacionesSupervisor; }
    public void setObservacionesSupervisor(String observacionesSupervisor) {this.observacionesSupervisor = observacionesSupervisor;}

}
