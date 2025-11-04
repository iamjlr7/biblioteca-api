package com.ej.biblioteca.biblioteca_api.web;

import com.ej.biblioteca.biblioteca_api.repo.MotivoMultaRepo;
import com.ej.biblioteca.biblioteca_api.model.MotivoMulta;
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
@RequestMapping("/api/motivos-multa")
@Tag(name = "Motivos de Multa", description = "Operaciones relacionadas con motivos de multa en la biblioteca")
public class MotivoMultaController {

    private final MotivoMultaRepo repo;

    public MotivoMultaController(MotivoMultaRepo repo) {
        this.repo = repo;
    }

    @GetMapping
    @Operation(
        summary = "Lista todos los motivos de multa",
        description = "Obtiene una lista completa de los motivos de multa registrados en la biblioteca"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de motivos de multa obtenida correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = MotivoMulta.class))
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content
        )
    })
    public ResponseEntity<List<MotivoMulta>> listar() {
        List<MotivoMulta> motivos = repo.findAll();
        return ResponseEntity.ok(motivos);
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Obtiene un motivo de multa por ID",
        description = "Busca un motivo de multa específico por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Motivo de multa encontrado",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = MotivoMulta.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Motivo de multa no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<MotivoMulta> obtener(@PathVariable Integer id) {
        Optional<MotivoMulta> motivo = repo.findById(id);
        return motivo.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(
        summary = "Crea un nuevo motivo de multa",
        description = "Registra un nuevo motivo de multa en el sistema"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Motivo de multa creado correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = MotivoMulta.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Datos inválidos",
            content = @Content()
        )
    })
    public ResponseEntity<MotivoMulta> crear(@RequestBody MotivoMulta motivo) {
        MotivoMulta nuevoMotivo = repo.save(motivo);
        return ResponseEntity.status(201).body(nuevoMotivo);
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Actualiza un motivo de multa",
        description = "Modifica los datos de un motivo de multa existente"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Motivo de multa actualizado correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = MotivoMulta.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Motivo de multa no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<MotivoMulta> actualizar(@PathVariable Integer id, @RequestBody MotivoMulta motivo) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        motivo.setIdMotivo(id);
        MotivoMulta motivoActualizado = repo.save(motivo);
        return ResponseEntity.ok(motivoActualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Elimina un motivo de multa",
        description = "Remueve un motivo de multa del sistema por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Motivo de multa eliminado correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Motivo de multa no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
