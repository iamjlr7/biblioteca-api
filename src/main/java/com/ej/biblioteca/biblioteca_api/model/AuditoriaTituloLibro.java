package com.ej.biblioteca.biblioteca_api.model;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "auditoria_titulo_libro")
public class AuditoriaTituloLibro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAud;

    @Column(length = 20)
    private String isbn;

    @Column(length = 200)
    private String tituloAnterior;

    @Column(length = 200)
    private String tituloNuevo;

    @Column(nullable = false)
    private Timestamp modificadoEn;

    private String usuario;

    // Getters y setters
    public Integer getIdAud() { return idAud; }
    public void setIdAud(Integer idAud) { this.idAud = idAud; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTituloAnterior() { return tituloAnterior; }
    public void setTituloAnterior(String tituloAnterior) { this.tituloAnterior = tituloAnterior; }

    public String getTituloNuevo() { return tituloNuevo; }
    public void setTituloNuevo(String tituloNuevo) { this.tituloNuevo = tituloNuevo; }

    public Timestamp getModificadoEn() { return modificadoEn; }
    public void setModificadoEn(Timestamp modificadoEn) { this.modificadoEn = modificadoEn; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
}
