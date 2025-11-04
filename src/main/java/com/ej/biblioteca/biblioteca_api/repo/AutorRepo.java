package com.ej.biblioteca.biblioteca_api.repo;

import com.ej.biblioteca.biblioteca_api.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepo extends JpaRepository<Autor, Integer> {}
