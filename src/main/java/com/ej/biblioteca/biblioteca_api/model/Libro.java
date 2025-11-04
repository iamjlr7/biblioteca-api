package com.ej.biblioteca.biblioteca_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "libro")
public class Libro {

    @Id
    @Column(length = 20)
    private String isbn;

    @Column(nullable = false, length = 200)
    private String titulo;

    private String editorial;
    private Integer anio;
    private String edicion;
    private String tema;

    // getters y setters
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }
    public Integer getAnio() { return anio; }
    public void setAnio(Integer anio) { this.anio = anio; }
    public String getEdicion() { return edicion; }
    public void setEdicion(String edicion) { this.edicion = edicion; }
    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }
}
