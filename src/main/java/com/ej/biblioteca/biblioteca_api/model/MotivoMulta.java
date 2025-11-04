package com.ej.biblioteca.biblioteca_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "motivo_multa")
public class MotivoMulta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMotivo;

    @Column(nullable = false, unique = true, length = 200)
    private String descripcion;

    // Getters y setters
    public Integer getIdMotivo() { return idMotivo; }
    public void setIdMotivo(Integer idMotivo) { this.idMotivo = idMotivo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
