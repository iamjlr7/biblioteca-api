package com.ej.biblioteca.biblioteca_api.repo;

import com.ej.biblioteca.biblioteca_api.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepo extends JpaRepository<Libro, String> {}
