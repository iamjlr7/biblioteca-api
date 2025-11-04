package com.ej.biblioteca.biblioteca_api.repo;

import com.ej.biblioteca.biblioteca_api.model.PrestamoItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrestamoItemRepo extends JpaRepository<PrestamoItem, PrestamoItem.PrestamoItemId> {}
