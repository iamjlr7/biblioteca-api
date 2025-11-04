package com.ej.biblioteca.biblioteca_api.repo;

import com.ej.biblioteca.biblioteca_api.model.Libro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LibroRepo extends JpaRepository<Libro, String> {

    @Query("SELECT DISTINCT l.editorial FROM Libro l WHERE l.editorial IS NOT NULL ORDER BY l.editorial")
    List<String> findDistinctEditorials();

    List<Libro> findByEditorial(String editorial);

    Page<Libro> findByEditorial(String editorial, Pageable pageable);

    Page<Libro> findAll(Pageable pageable);
}
