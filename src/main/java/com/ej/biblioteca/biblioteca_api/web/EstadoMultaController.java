package com.ej.biblioteca.biblioteca_api.web;

import com.ej.biblioteca.biblioteca_api.repo.EstadoMultaRepo;
import com.ej.biblioteca.biblioteca_api.model.EstadoMulta;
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
@RequestMapping("/api/estados-multa")
@Tag(name = "Estados de Multa", description = "Operaciones relacionadas con estados de multa en la biblioteca")
public class EstadoMultaController {

    private final EstadoMultaRepo repo;

    public EstadoMultaController(EstadoMultaRepo repo) {
        this.repo = repo;
    }

    @GetMapping
    @Operation(
        summary = "Lista todos los estados de multa",
        description = "Obtiene una lista completa de los estados de multa registrados en la biblioteca"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de estados de multa obtenida correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = EstadoMulta.class))
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content
        )
    })
    public ResponseEntity<List<EstadoMulta>> listar() {
        List<EstadoMulta> estados = repo.findAll();
        return ResponseEntity.ok(estados);
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Obtiene un estado de multa por ID",
        description = "Busca un estado de multa específico por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Estado de multa encontrado",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = EstadoMulta.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Estado de multa no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<EstadoMulta> obtener(@PathVariable Integer id) {
        Optional<EstadoMulta> estado = repo.findById(id);
        return estado.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(
        summary = "Crea un nuevo estado de multa",
        description = "Registra un nuevo estado de multa en el sistema"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Estado de multa creado correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = EstadoMulta.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Datos inválidos",
            content = @Content
        )
    })
    public ResponseEntity<EstadoMulta> crear(@RequestBody EstadoMulta estado) {
        EstadoMulta nuevoEstado = repo.save(estado);
        return ResponseEntity.status(201).body(nuevoEstado);
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Actualiza un estado de multa",
        description = "Modifica los datos de un estado de multa existente"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Estado de multa actualizado correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = EstadoMulta.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Estado de multa no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<EstadoMulta> actualizar(@PathVariable Integer id, @RequestBody EstadoMulta estado) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        estado.setIdEstadoMulta(id);
        EstadoMulta estadoActualizado = repo.save(estado);
        return ResponseEntity.ok(estadoActualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Elimina un estado de multa",
        description = "Remueve un estado de multa del sistema por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Estado de multa eliminado correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Estado de multa no encontrado",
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
