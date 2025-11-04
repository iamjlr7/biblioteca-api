package com.ej.biblioteca.biblioteca_api.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "ejemplar")
public class Ejemplar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEjemplar;

    @Column(nullable = false, unique = true, length = 50)
    private String codigoBarras;

    private Integer numero;
    private String ubicacion;
    private String estado;
    private LocalDate fechaAdquisicion;

    @ManyToOne
    @JoinColumn(name = "isbn")
    private Libro libro;

    // Getters y setters
    public Integer getIdEjemplar() { return idEjemplar; }
    public void setIdEjemplar(Integer idEjemplar) { this.idEjemplar = idEjemplar; }

    public String getCodigoBarras() { return codigoBarras; }
    public void setCodigoBarras(String codigoBarras) { this.codigoBarras = codigoBarras; }

    public Integer getNumero() { return numero; }
    public void setNumero(Integer numero) { this.numero = numero; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public LocalDate getFechaAdquisicion() { return fechaAdquisicion; }
    public void setFechaAdquisicion(LocalDate fechaAdquisicion) { this.fechaAdquisicion = fechaAdquisicion; }

    public Libro getLibro() { return libro; }
    public void setLibro(Libro libro) { this.libro = libro; }
}
