package com.ej.biblioteca.biblioteca_api.repo;

import com.ej.biblioteca.biblioteca_api.model.Multa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MultaRepo extends JpaRepository<Multa, Integer> {
    List<Multa> findTop5ByOrderByFechaMultaDesc();
    List<Multa> findByEstadoIdEstadoMulta(Integer idEstado);
}
