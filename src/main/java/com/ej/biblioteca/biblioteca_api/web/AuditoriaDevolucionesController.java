package com.ej.biblioteca.biblioteca_api.web;

import com.ej.biblioteca.biblioteca_api.repo.AuditoriaDevolucionesRepo;
import com.ej.biblioteca.biblioteca_api.model.AuditoriaDevoluciones;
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
@RequestMapping("/api/auditoria-devoluciones")
@Tag(name = "Auditoría de Devoluciones", description = "Operaciones de lectura para auditoría de devoluciones en la biblioteca")
public class AuditoriaDevolucionesController {

    private final AuditoriaDevolucionesRepo repo;

    public AuditoriaDevolucionesController(AuditoriaDevolucionesRepo repo) {
        this.repo = repo;
    }

    @GetMapping
    @Operation(
        summary = "Lista todas las auditorías de devoluciones",
        description = "Obtiene una lista completa de las auditorías de devoluciones registradas en la biblioteca"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de auditorías de devoluciones obtenida correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = AuditoriaDevoluciones.class))
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content
        )
    })
    public ResponseEntity<List<AuditoriaDevoluciones>> listar() {
        List<AuditoriaDevoluciones> auditorias = repo.findAll();
        return ResponseEntity.ok(auditorias);
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Obtiene una auditoría de devolución por ID",
        description = "Busca una auditoría de devolución específica por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Auditoría de devolución encontrada",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = AuditoriaDevoluciones.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Auditoría de devolución no encontrada",
            content = @Content
        )
    })
    public ResponseEntity<AuditoriaDevoluciones> obtener(@PathVariable Integer id) {
        Optional<AuditoriaDevoluciones> auditoria = repo.findById(id);
        return auditoria.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
