package com.ej.biblioteca.biblioteca_api.web;

import com.ej.biblioteca.biblioteca_api.repo.AutorRepo;
import com.ej.biblioteca.biblioteca_api.model.Autor;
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
@RequestMapping("/api/autores")
@Tag(name = "Autores", description = "Operaciones relacionadas con autores de libros en la biblioteca")
public class AutorController {

    private final AutorRepo repo;

    public AutorController(AutorRepo repo) {
        this.repo = repo;
    }

    @GetMapping
    @Operation(
        summary = "Lista todos los autores",
        description = "Obtiene una lista completa de los autores registrados en la biblioteca"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de autores obtenida correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Autor.class))
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content
        )
    })
    public ResponseEntity<List<Autor>> listar() {
        List<Autor> autores = repo.findAll();
        return ResponseEntity.ok(autores);
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Obtiene un autor por ID",
        description = "Busca un autor específico por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Autor encontrado",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Autor.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Autor no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<Autor> obtener(@PathVariable Integer id) {
        Optional<Autor> autor = repo.findById(id);
        return autor.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(
        summary = "Crea un nuevo autor",
        description = "Registra un nuevo autor en el sistema"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Autor creado correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Autor.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Datos inválidos",
            content = @Content
        )
    })
    public ResponseEntity<Autor> crear(@RequestBody Autor autor) {
        Autor nuevoAutor = repo.save(autor);
        return ResponseEntity.status(201).body(nuevoAutor);
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Actualiza un autor",
        description = "Modifica los datos de un autor existente"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Autor actualizado correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Autor.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Autor no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<Autor> actualizar(@PathVariable Integer id, @RequestBody Autor autor) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        autor.setIdAutor(id);
        Autor autorActualizado = repo.save(autor);
        return ResponseEntity.ok(autorActualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Elimina un autor",
        description = "Remueve un autor del sistema por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Autor eliminado correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Autor no encontrado",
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
