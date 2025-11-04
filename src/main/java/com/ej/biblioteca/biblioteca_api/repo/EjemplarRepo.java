package com.ej.biblioteca.biblioteca_api.repo;

import com.ej.biblioteca.biblioteca_api.model.Ejemplar;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EjemplarRepo extends JpaRepository<Ejemplar, Integer> {}
