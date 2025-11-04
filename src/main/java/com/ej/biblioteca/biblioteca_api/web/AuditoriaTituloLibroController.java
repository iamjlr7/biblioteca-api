package com.ej.biblioteca.biblioteca_api.web;

import com.ej.biblioteca.biblioteca_api.repo.AuditoriaTituloLibroRepo;
import com.ej.biblioteca.biblioteca_api.model.AuditoriaTituloLibro;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/auditoria-titulos-libro")
@Tag(name = "Auditoría de Títulos de Libro", description = "Operaciones de lectura para auditoría de títulos de libro en la biblioteca")
public class AuditoriaTituloLibroController {

    private final AuditoriaTituloLibroRepo repo;

    public AuditoriaTituloLibroController(AuditoriaTituloLibroRepo repo) {
        this.repo = repo;
    }

    @GetMapping
    @Operation(
        summary = "Lista todas las auditorías de títulos de libro",
        description = "Obtiene una lista completa de las auditorías de títulos de libro registradas en la biblioteca"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de auditorías de títulos de libro obtenida correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = AuditoriaTituloLibro.class))
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content
        )
    })
    public ResponseEntity<List<AuditoriaTituloLibro>> listar() {
        List<AuditoriaTituloLibro> auditorias = repo.findAll();
        return ResponseEntity.ok(auditorias);
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Obtiene una auditoría de título de libro por ID",
        description = "Busca una auditoría de título de libro específica por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Auditoría de título de libro encontrada",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = AuditoriaTituloLibro.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Auditoría de título de libro no encontrada",
            content = @Content
        )
    })
    public ResponseEntity<AuditoriaTituloLibro> obtener(@PathVariable Integer id) {
        Optional<AuditoriaTituloLibro> auditoria = repo.findById(id);
        return auditoria.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
