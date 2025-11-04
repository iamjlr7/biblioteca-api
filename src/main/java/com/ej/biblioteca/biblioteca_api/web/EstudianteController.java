package com.ej.biblioteca.biblioteca_api.web;

import com.ej.biblioteca.biblioteca_api.repo.EstudianteRepo;
import com.ej.biblioteca.biblioteca_api.model.Estudiante;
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
@RequestMapping("/api/estudiantes")
@Tag(name = "Estudiantes", description = "Operaciones relacionadas con estudiantes en la biblioteca")
public class EstudianteController {

    private final EstudianteRepo repo;

    public EstudianteController(EstudianteRepo repo) {
        this.repo = repo;
    }

    @GetMapping
    @Operation(
        summary = "Lista todos los estudiantes",
        description = "Obtiene una lista completa de los estudiantes registrados en la biblioteca"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de estudiantes obtenida correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Estudiante.class))
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content
        )
    })
    public ResponseEntity<List<Estudiante>> listar() {
        List<Estudiante> estudiantes = repo.findAll();
        return ResponseEntity.ok(estudiantes);
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Obtiene un estudiante por ID",
        description = "Busca un estudiante específico por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Estudiante encontrado",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Estudiante.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Estudiante no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<Estudiante> obtener(@PathVariable Integer id) {
        Optional<Estudiante> estudiante = repo.findById(id);
        return estudiante.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(
        summary = "Crea un nuevo estudiante",
        description = "Registra un nuevo estudiante en el sistema"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Estudiante creado correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Estudiante.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Datos inválidos o código ya existe",
            content = @Content
        )
    })
    public ResponseEntity<Estudiante> crear(@RequestBody Estudiante estudiante) {
        // Verificar si el código ya existe
        if (repo.findByCodigo(estudiante.getCodigo()) != null) {
            return ResponseEntity.badRequest().build();
        }
        Estudiante nuevoEstudiante = repo.save(estudiante);
        return ResponseEntity.status(201).body(nuevoEstudiante);
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Actualiza un estudiante",
        description = "Modifica los datos de un estudiante existente"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Estudiante actualizado correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Estudiante.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Estudiante no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<Estudiante> actualizar(@PathVariable Integer id, @RequestBody Estudiante estudiante) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        estudiante.setIdEstudiante(id);
        Estudiante estudianteActualizado = repo.save(estudiante);
        return ResponseEntity.ok(estudianteActualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Elimina un estudiante",
        description = "Remueve un estudiante del sistema por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Estudiante eliminado correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Estudiante no encontrado",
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
