package com.ej.biblioteca.biblioteca_api.repo;

import com.ej.biblioteca.biblioteca_api.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudianteRepo extends JpaRepository<Estudiante, Integer> {
    Estudiante findByCodigo(String codigo);
}
