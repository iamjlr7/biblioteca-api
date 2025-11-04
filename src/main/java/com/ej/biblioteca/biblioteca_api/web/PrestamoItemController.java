package com.ej.biblioteca.biblioteca_api.web;

import com.ej.biblioteca.biblioteca_api.repo.PrestamoItemRepo;
import com.ej.biblioteca.biblioteca_api.repo.PrestamoRepo;
import com.ej.biblioteca.biblioteca_api.repo.EjemplarRepo;
import com.ej.biblioteca.biblioteca_api.model.PrestamoItem;
import com.ej.biblioteca.biblioteca_api.model.Prestamo;
import com.ej.biblioteca.biblioteca_api.model.Ejemplar;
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
@RequestMapping("/api/prestamo-items")
@Tag(name = "Items de Préstamo", description = "Operaciones relacionadas con items de préstamo en la biblioteca")
public class PrestamoItemController {

    private final PrestamoItemRepo repo;
    private final PrestamoRepo prestamoRepo;
    private final EjemplarRepo ejemplarRepo;

    public PrestamoItemController(PrestamoItemRepo repo, PrestamoRepo prestamoRepo, EjemplarRepo ejemplarRepo) {
        this.repo = repo;
        this.prestamoRepo = prestamoRepo;
        this.ejemplarRepo = ejemplarRepo;
    }

    @GetMapping
    @Operation(
        summary = "Lista todos los items de préstamo",
        description = "Obtiene una lista completa de los items de préstamo registrados en la biblioteca"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de items de préstamo obtenida correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = PrestamoItem.class))
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content
        )
    })
    public ResponseEntity<List<PrestamoItem>> listar() {
        List<PrestamoItem> prestamoItems = repo.findAll();
        return ResponseEntity.ok(prestamoItems);
    }

    @GetMapping("/{idPrestamo}/{idEjemplar}")
    @Operation(
        summary = "Obtiene un item de préstamo por IDs compuestos",
        description = "Busca un item de préstamo específico por ID de préstamo e ID de ejemplar"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Item de préstamo encontrado",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = PrestamoItem.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Item de préstamo no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<PrestamoItem> obtener(@PathVariable Integer idPrestamo, @PathVariable Integer idEjemplar) {
        PrestamoItem.PrestamoItemId id = new PrestamoItem.PrestamoItemId(idPrestamo, idEjemplar);
        Optional<PrestamoItem> prestamoItem = repo.findById(id);
        return prestamoItem.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(
        summary = "Crea un nuevo item de préstamo",
        description = "Registra un nuevo item de préstamo en el sistema, asociándolo a préstamo y ejemplar existentes"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Item de préstamo creado correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = PrestamoItem.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Datos inválidos o entidades relacionadas no encontradas",
            content = @Content()
        )
    })
    public ResponseEntity<PrestamoItem> crear(@RequestBody PrestamoItem prestamoItem) {
        // Verificar que el préstamo existe
        if (prestamoItem.getIdPrestamo() != null) {
            Optional<Prestamo> prestamo = prestamoRepo.findById(prestamoItem.getIdPrestamo());
            if (prestamo.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            prestamoItem.setPrestamo(prestamo.get());
        }
        // Verificar que el ejemplar existe
        if (prestamoItem.getIdEjemplar() != null) {
            Optional<Ejemplar> ejemplar = ejemplarRepo.findById(prestamoItem.getIdEjemplar());
            if (ejemplar.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            prestamoItem.setEjemplar(ejemplar.get());
        }
        PrestamoItem nuevoPrestamoItem = repo.save(prestamoItem);
        return ResponseEntity.status(201).body(nuevoPrestamoItem);
    }

    @PutMapping("/{idPrestamo}/{idEjemplar}")
    @Operation(
        summary = "Actualiza un item de préstamo",
        description = "Modifica los datos de un item de préstamo existente"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Item de préstamo actualizado correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = PrestamoItem.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Item de préstamo no encontrado",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Entidades relacionadas no encontradas",
            content = @Content
        )
    })
    public ResponseEntity<PrestamoItem> actualizar(@PathVariable Integer idPrestamo, @PathVariable Integer idEjemplar, @RequestBody PrestamoItem prestamoItem) {
        PrestamoItem.PrestamoItemId id = new PrestamoItem.PrestamoItemId(idPrestamo, idEjemplar);
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        // Verificar entidades relacionadas si se están cambiando
        if (prestamoItem.getIdPrestamo() != null && !prestamoItem.getIdPrestamo().equals(idPrestamo)) {
            Optional<Prestamo> prestamo = prestamoRepo.findById(prestamoItem.getIdPrestamo());
            if (prestamo.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            prestamoItem.setPrestamo(prestamo.get());
        }
        if (prestamoItem.getIdEjemplar() != null && !prestamoItem.getIdEjemplar().equals(idEjemplar)) {
            Optional<Ejemplar> ejemplar = ejemplarRepo.findById(prestamoItem.getIdEjemplar());
            if (ejemplar.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            prestamoItem.setEjemplar(ejemplar.get());
        }
        prestamoItem.setIdPrestamo(idPrestamo);
        prestamoItem.setIdEjemplar(idEjemplar);
        PrestamoItem prestamoItemActualizado = repo.save(prestamoItem);
        return ResponseEntity.ok(prestamoItemActualizado);
    }

    @DeleteMapping("/{idPrestamo}/{idEjemplar}")
    @Operation(
        summary = "Elimina un item de préstamo",
        description = "Remueve un item de préstamo del sistema por sus IDs compuestos"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Item de préstamo eliminado correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Item de préstamo no encontrado",
            content = @Content
        )
    })
    public ResponseEntity<Void> eliminar(@PathVariable Integer idPrestamo, @PathVariable Integer idEjemplar) {
        PrestamoItem.PrestamoItemId id = new PrestamoItem.PrestamoItemId(idPrestamo, idEjemplar);
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
