package com.ej.biblioteca.biblioteca_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "estado_multa")
public class EstadoMulta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estado")
    private Integer idEstadoMulta;

    @Column(nullable = false, unique = true, length = 100)
    private String descripcion;

    // Getters y setters
    public Integer getIdEstadoMulta() { return idEstadoMulta; }
    public void setIdEstadoMulta(Integer idEstadoMulta) { this.idEstadoMulta = idEstadoMulta; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
