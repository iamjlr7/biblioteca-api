package com.ej.biblioteca.biblioteca_api.web;

import com.ej.biblioteca.biblioteca_api.repo.LibroRepo;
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
@RequestMapping("/api/libros")
@Tag(name = "Libros", description = "Operaciones relacionadas con libros en la biblioteca")
public class LibroController {

    private final LibroRepo repo;

    public LibroController(LibroRepo repo) {
        this.repo = repo;
    }

    @GetMapping
    @Operation(
        summary = "Lista todos los libros",
        description = "Obtiene una lista completa de los libros disponibles en la biblioteca"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de libros obtenida correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Libro.class))
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content
        )
    })
    public ResponseEntity<List<Libro>> listar() {
        List<Libro> libros = repo.findAll();
        return ResponseEntity.ok(libros);
    }

    @GetMapping("/{isbn}")
    @Operation(
        summary = "Obtiene un libro por ISBN",
        description = "Busca un libro específico por su ISBN"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Libro encontrado",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Libro.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Libro no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<Libro> obtener(@PathVariable String isbn) {
        Optional<Libro> libro = repo.findById(isbn);
        return libro.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(
        summary = "Crea un nuevo libro",
        description = "Registra un nuevo libro en el sistema"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Libro creado correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Libro.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Datos inválidos",
            content = @Content
        )
    })
    public ResponseEntity<Libro> crear(@RequestBody Libro libro) {
        Libro nuevoLibro = repo.save(libro);
        return ResponseEntity.status(201).body(nuevoLibro);
    }

    @PutMapping("/{isbn}")
    @Operation(
        summary = "Actualiza un libro",
        description = "Modifica los datos de un libro existente"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Libro actualizado correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Libro.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Libro no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<Libro> actualizar(@PathVariable String isbn, @RequestBody Libro libro) {
        if (!repo.existsById(isbn)) {
            return ResponseEntity.notFound().build();
        }
        libro.setIsbn(isbn);
        Libro libroActualizado = repo.save(libro);
        return ResponseEntity.ok(libroActualizado);
    }

    @DeleteMapping("/{isbn}")
    @Operation(
        summary = "Elimina un libro",
        description = "Remueve un libro del sistema por su ISBN"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Libro eliminado correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Libro no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<Void> eliminar(@PathVariable String isbn) {
        if (!repo.existsById(isbn)) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(isbn);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/ping")
    @Operation(
        summary = "Verifica si el servicio está activo",
        description = "Retorna 'ok' si el servicio está funcionando correctamente"
    )
    public String ping() {
        return "ok";
    }
}
