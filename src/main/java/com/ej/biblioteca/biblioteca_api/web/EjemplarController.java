package com.ej.biblioteca.biblioteca_api.web;

import com.ej.biblioteca.biblioteca_api.repo.EjemplarRepo;
import com.ej.biblioteca.biblioteca_api.repo.LibroRepo;
import com.ej.biblioteca.biblioteca_api.model.Ejemplar;
import com.ej.biblioteca.biblioteca_api.model.Libro;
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
@RequestMapping("/api/ejemplares")
@Tag(name = "Ejemplares", description = "Operaciones relacionadas con ejemplares de libros en la biblioteca")
public class EjemplarController {

    private final EjemplarRepo repo;
    private final LibroRepo libroRepo;

    public EjemplarController(EjemplarRepo repo, LibroRepo libroRepo) {
        this.repo = repo;
        this.libroRepo = libroRepo;
    }

    @GetMapping
    @Operation(
        summary = "Lista todos los ejemplares",
        description = "Obtiene una lista completa de los ejemplares disponibles en la biblioteca"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de ejemplares obtenida correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Ejemplar.class))
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content
        )
    })
    public ResponseEntity<List<Ejemplar>> listar() {
        List<Ejemplar> ejemplares = repo.findAll();
        return ResponseEntity.ok(ejemplares);
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Obtiene un ejemplar por ID",
        description = "Busca un ejemplar específico por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Ejemplar encontrado",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Ejemplar.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Ejemplar no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<Ejemplar> obtener(@PathVariable Integer id) {
        Optional<Ejemplar> ejemplar = repo.findById(id);
        return ejemplar.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(
        summary = "Crea un nuevo ejemplar",
        description = "Registra un nuevo ejemplar en el sistema, asociándolo a un libro existente"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Ejemplar creado correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Ejemplar.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Datos inválidos o libro no encontrado",
            content = @Content()
        )
    })
    public ResponseEntity<Ejemplar> crear(@RequestBody Ejemplar ejemplar) {
        // Verificar que el libro existe
        if (ejemplar.getLibro() != null && ejemplar.getLibro().getIsbn() != null) {
            Optional<Libro> libro = libroRepo.findById(ejemplar.getLibro().getIsbn());
            if (libro.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            ejemplar.setLibro(libro.get());
        }
        Ejemplar nuevoEjemplar = repo.save(ejemplar);
        return ResponseEntity.status(201).body(nuevoEjemplar);
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Actualiza un ejemplar",
        description = "Modifica los datos de un ejemplar existente"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Ejemplar actualizado correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Ejemplar.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Ejemplar no encontrado",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Libro no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<Ejemplar> actualizar(@PathVariable Integer id, @RequestBody Ejemplar ejemplar) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        // Verificar que el libro existe si se está cambiando
        if (ejemplar.getLibro() != null && ejemplar.getLibro().getIsbn() != null) {
            Optional<Libro> libro = libroRepo.findById(ejemplar.getLibro().getIsbn());
            if (libro.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            ejemplar.setLibro(libro.get());
        }
        ejemplar.setIdEjemplar(id);
        Ejemplar ejemplarActualizado = repo.save(ejemplar);
        return ResponseEntity.ok(ejemplarActualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Elimina un ejemplar",
        description = "Remueve un ejemplar del sistema por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Ejemplar eliminado correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Ejemplar no encontrado",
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
