package com.ej.biblioteca.biblioteca_api.web;

import com.ej.biblioteca.biblioteca_api.repo.PrestamoRepo;
import com.ej.biblioteca.biblioteca_api.repo.EstudianteRepo;
import com.ej.biblioteca.biblioteca_api.model.Prestamo;
import com.ej.biblioteca.biblioteca_api.model.Estudiante;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/prestamos")
@Tag(name = "Préstamos", description = "Operaciones relacionadas con préstamos de libros en la biblioteca")
public class PrestamoController {

    private final PrestamoRepo repo;
    private final EstudianteRepo estudianteRepo;

    public PrestamoController(PrestamoRepo repo, EstudianteRepo estudianteRepo) {
        this.repo = repo;
        this.estudianteRepo = estudianteRepo;
    }

    @GetMapping
    @Operation(
        summary = "Lista todos los préstamos",
        description = "Obtiene una lista completa de los préstamos registrados en la biblioteca"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de préstamos obtenida correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Prestamo.class))
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content
        )
    })
    public ResponseEntity<List<Prestamo>> listar() {
        List<Prestamo> prestamos = repo.findAll();
        return ResponseEntity.ok(prestamos);
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Obtiene un préstamo por ID",
        description = "Busca un préstamo específico por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Préstamo encontrado",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Prestamo.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Préstamo no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<Prestamo> obtener(@PathVariable Integer id) {
        Optional<Prestamo> prestamo = repo.findById(id);
        return prestamo.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(
        summary = "Crea un nuevo préstamo",
        description = "Registra un nuevo préstamo en el sistema, asociándolo a un estudiante existente"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Préstamo creado correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Prestamo.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Datos inválidos o estudiante no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<Prestamo> crear(@RequestBody Prestamo prestamo) {
        // Verificar que el estudiante existe
        if (prestamo.getEstudiante() != null && prestamo.getEstudiante().getIdEstudiante() != null) {
            Optional<Estudiante> estudiante = estudianteRepo.findById(prestamo.getEstudiante().getIdEstudiante());
            if (estudiante.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            prestamo.setEstudiante(estudiante.get());
        }
        Prestamo nuevoPrestamo = repo.save(prestamo);
        return ResponseEntity.status(201).body(nuevoPrestamo);
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Actualiza un préstamo",
        description = "Modifica los datos de un préstamo existente"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Préstamo actualizado correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Prestamo.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Préstamo no encontrado",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Estudiante no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<Prestamo> actualizar(@PathVariable Integer id, @RequestBody Prestamo prestamo) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        // Verificar que el estudiante existe si se está cambiando
        if (prestamo.getEstudiante() != null && prestamo.getEstudiante().getIdEstudiante() != null) {
            Optional<Estudiante> estudiante = estudianteRepo.findById(prestamo.getEstudiante().getIdEstudiante());
            if (estudiante.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            prestamo.setEstudiante(estudiante.get());
        }
        prestamo.setIdPrestamo(id);
        Prestamo prestamoActualizado = repo.save(prestamo);
        return ResponseEntity.ok(prestamoActualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Elimina un préstamo",
        description = "Remueve un préstamo del sistema por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Préstamo eliminado correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Préstamo no encontrado",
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

    @PutMapping("/{id}/devolver")
    @Operation(
        summary = "Marca un préstamo como devuelto",
        description = "Actualiza la fecha de devolución real del préstamo a la fecha actual y cambia el estado a 'Devuelto'"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Préstamo marcado como devuelto correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Prestamo.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Préstamo no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<Prestamo> devolver(@PathVariable Integer id) {
        Optional<Prestamo> optionalPrestamo = repo.findById(id);
        if (optionalPrestamo.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Prestamo prestamo = optionalPrestamo.get();
        prestamo.setFechaDevolucionReal(LocalDate.now());
        prestamo.setEstado("Devuelto");
        Prestamo prestamoActualizado = repo.save(prestamo);
        return ResponseEntity.ok(prestamoActualizado);
    }
}
