package com.ej.biblioteca.biblioteca_api.repo;

import com.ej.biblioteca.biblioteca_api.model.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrestamoRepo extends JpaRepository<Prestamo, Integer> {
    List<Prestamo> findTop5ByOrderByFechaPrestamoDesc();
    List<Prestamo> findByEstado(String estado);
}
