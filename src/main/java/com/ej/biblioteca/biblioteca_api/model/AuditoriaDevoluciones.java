package com.ej.biblioteca.biblioteca_api.model;

import jakarta.persistence.*;
import java.sql.Timestamp;
import java.time.LocalDate;
import com.ej.biblioteca.biblioteca_api.model.Estudiante;
import com.ej.biblioteca.biblioteca_api.model.Ejemplar;

@Entity
@Table(name = "auditoria_devoluciones")
public class AuditoriaDevoluciones {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAud;

    private Integer idPrestamo;

    @ManyToOne
    @JoinColumn(name = "idEjemplar")
    private Ejemplar ejemplar;

    @ManyToOne
    @JoinColumn(name = "idEstudiante")
    private Estudiante estudiante;

    private LocalDate fechaPrestamo;
    private LocalDate fechaCompromiso;
    private LocalDate fechaDevolucion;

    @Column(nullable = false)
    private Timestamp creadoEn;

    // Getters y setters
    public Integer getIdAud() { return idAud; }
    public void setIdAud(Integer idAud) { this.idAud = idAud; }

    public Integer getIdPrestamo() { return idPrestamo; }
    public void setIdPrestamo(Integer idPrestamo) { this.idPrestamo = idPrestamo; }

    public Ejemplar getEjemplar() { return ejemplar; }
    public void setEjemplar(Ejemplar ejemplar) { this.ejemplar = ejemplar; }

    public Estudiante getEstudiante() { return estudiante; }
    public void setEstudiante(Estudiante estudiante) { this.estudiante = estudiante; }

    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public void setFechaPrestamo(LocalDate fechaPrestamo) { this.fechaPrestamo = fechaPrestamo; }

    public LocalDate getFechaCompromiso() { return fechaCompromiso; }
    public void setFechaCompromiso(LocalDate fechaCompromiso) { this.fechaCompromiso = fechaCompromiso; }

    public LocalDate getFechaDevolucion() { return fechaDevolucion; }
    public void setFechaDevolucion(LocalDate fechaDevolucion) { this.fechaDevolucion = fechaDevolucion; }

    public Timestamp getCreadoEn() { return creadoEn; }
    public void setCreadoEn(Timestamp creadoEn) { this.creadoEn = creadoEn; }
}
