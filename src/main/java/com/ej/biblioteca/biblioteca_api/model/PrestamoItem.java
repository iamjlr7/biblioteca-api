package com.ej.biblioteca.biblioteca_api.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "prestamo_item")
@IdClass(PrestamoItem.PrestamoItemId.class)
public class PrestamoItem {

    @Id
    @Column(name = "id_prestamo")
    private Integer idPrestamo;

    @Id
    @Column(name = "id_ejemplar")
    private Integer idEjemplar;

    @Column(name = "fecha_compromiso")
    private LocalDate fechaCompromiso;

    @Column(name = "fecha_devolucion")
    private LocalDate fechaDevolucion;

    @Column(name = "estado_item", length = 50)
    private String estadoItem;

    // Relaciones (opcional si quieres acceder a los objetos directamente)
    @ManyToOne
    @JoinColumn(name = "id_prestamo", insertable = false, updatable = false)
    private Prestamo prestamo;

    @ManyToOne
    @JoinColumn(name = "id_ejemplar", insertable = false, updatable = false)
    private Ejemplar ejemplar;

    // Getters y setters
    public Integer getIdPrestamo() { return idPrestamo; }
    public void setIdPrestamo(Integer idPrestamo) { this.idPrestamo = idPrestamo; }

    public Integer getIdEjemplar() { return idEjemplar; }
    public void setIdEjemplar(Integer idEjemplar) { this.idEjemplar = idEjemplar; }

    public LocalDate getFechaCompromiso() { return fechaCompromiso; }
    public void setFechaCompromiso(LocalDate fechaCompromiso) { this.fechaCompromiso = fechaCompromiso; }

    public LocalDate getFechaDevolucion() { return fechaDevolucion; }
    public void setFechaDevolucion(LocalDate fechaDevolucion) { this.fechaDevolucion = fechaDevolucion; }

    public String getEstadoItem() { return estadoItem; }
    public void setEstadoItem(String estadoItem) { this.estadoItem = estadoItem; }

    public Prestamo getPrestamo() { return prestamo; }
    public void setPrestamo(Prestamo prestamo) { this.prestamo = prestamo; }

    public Ejemplar getEjemplar() { return ejemplar; }
    public void setEjemplar(Ejemplar ejemplar) { this.ejemplar = ejemplar; }

    // Clase interna para la clave compuesta
    public static class PrestamoItemId implements Serializable {
        private Integer idPrestamo;
        private Integer idEjemplar;

        public PrestamoItemId() {}

        public PrestamoItemId(Integer idPrestamo, Integer idEjemplar) {
            this.idPrestamo = idPrestamo;
            this.idEjemplar = idEjemplar;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof PrestamoItemId)) return false;
            PrestamoItemId that = (PrestamoItemId) o;
            return Objects.equals(idPrestamo, that.idPrestamo) &&
                   Objects.equals(idEjemplar, that.idEjemplar);
        }

        @Override
        public int hashCode() {
            return Objects.hash(idPrestamo, idEjemplar);
        }
    }
}
