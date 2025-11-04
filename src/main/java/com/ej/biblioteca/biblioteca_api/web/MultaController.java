package com.ej.biblioteca.biblioteca_api.web;

import com.ej.biblioteca.biblioteca_api.repo.MultaRepo;
import com.ej.biblioteca.biblioteca_api.repo.PrestamoRepo;
import com.ej.biblioteca.biblioteca_api.repo.EjemplarRepo;
import com.ej.biblioteca.biblioteca_api.repo.MotivoMultaRepo;
import com.ej.biblioteca.biblioteca_api.repo.EstadoMultaRepo;
import com.ej.biblioteca.biblioteca_api.model.Multa;
import com.ej.biblioteca.biblioteca_api.model.Prestamo;
import com.ej.biblioteca.biblioteca_api.model.Ejemplar;
import com.ej.biblioteca.biblioteca_api.model.MotivoMulta;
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
@RequestMapping("/api/multas")
@Tag(name = "Multas", description = "Operaciones relacionadas con multas en la biblioteca")
public class MultaController {

    private final MultaRepo repo;
    private final PrestamoRepo prestamoRepo;
    private final EjemplarRepo ejemplarRepo;
    private final MotivoMultaRepo motivoMultaRepo;
    private final EstadoMultaRepo estadoMultaRepo;

    public MultaController(MultaRepo repo, PrestamoRepo prestamoRepo, EjemplarRepo ejemplarRepo,
                          MotivoMultaRepo motivoMultaRepo, EstadoMultaRepo estadoMultaRepo) {
        this.repo = repo;
        this.prestamoRepo = prestamoRepo;
        this.ejemplarRepo = ejemplarRepo;
        this.motivoMultaRepo = motivoMultaRepo;
        this.estadoMultaRepo = estadoMultaRepo;
    }

    @GetMapping
    @Operation(
        summary = "Lista todas las multas",
        description = "Obtiene una lista completa de las multas registradas en la biblioteca"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de multas obtenida correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Multa.class))
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content
        )
    })
    public ResponseEntity<List<Multa>> listar() {
        List<Multa> multas = repo.findAll();
        return ResponseEntity.ok(multas);
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Obtiene una multa por ID",
        description = "Busca una multa específica por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Multa encontrada",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Multa.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Multa no encontrada",
            content = @Content
        )
    })
    public ResponseEntity<Multa> obtener(@PathVariable Integer id) {
        Optional<Multa> multa = repo.findById(id);
        return multa.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(
        summary = "Crea una nueva multa",
        description = "Registra una nueva multa en el sistema, asociándola a préstamo, ejemplar, motivo y estado existentes"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Multa creada correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Multa.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Datos inválidos o entidades relacionadas no encontradas",
            content = @Content
        )
    })
    public ResponseEntity<Multa> crear(@RequestBody Multa multa) {
        // Verificar que el préstamo existe
        if (multa.getPrestamo() != null && multa.getPrestamo().getIdPrestamo() != null) {
            Optional<Prestamo> prestamo = prestamoRepo.findById(multa.getPrestamo().getIdPrestamo());
            if (prestamo.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            multa.setPrestamo(prestamo.get());
        }
        // Verificar que el ejemplar existe
        if (multa.getEjemplar() != null && multa.getEjemplar().getIdEjemplar() != null) {
            Optional<Ejemplar> ejemplar = ejemplarRepo.findById(multa.getEjemplar().getIdEjemplar());
            if (ejemplar.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            multa.setEjemplar(ejemplar.get());
        }
        // Verificar que el motivo existe
        if (multa.getMotivo() != null && multa.getMotivo().getIdMotivo() != null) {
            Optional<MotivoMulta> motivo = motivoMultaRepo.findById(multa.getMotivo().getIdMotivo());
            if (motivo.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            multa.setMotivo(motivo.get());
        }
        // Verificar que el estado existe
        if (multa.getEstado() != null && multa.getEstado().getIdEstadoMulta() != null) {
            Optional<EstadoMulta> estado = estadoMultaRepo.findById(multa.getEstado().getIdEstadoMulta());
            if (estado.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            multa.setEstado(estado.get());
        }
        Multa nuevaMulta = repo.save(multa);
        return ResponseEntity.status(201).body(nuevaMulta);
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Actualiza una multa",
        description = "Modifica los datos de una multa existente"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Multa actualizada correctamente",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Multa.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Multa no encontrada",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Entidades relacionadas no encontradas",
            content = @Content
        )
    })
    public ResponseEntity<Multa> actualizar(@PathVariable Integer id, @RequestBody Multa multa) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        // Verificar entidades relacionadas si se están cambiando
        if (multa.getPrestamo() != null && multa.getPrestamo().getIdPrestamo() != null) {
            Optional<Prestamo> prestamo = prestamoRepo.findById(multa.getPrestamo().getIdPrestamo());
            if (prestamo.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            multa.setPrestamo(prestamo.get());
        }
        if (multa.getEjemplar() != null && multa.getEjemplar().getIdEjemplar() != null) {
            Optional<Ejemplar> ejemplar = ejemplarRepo.findById(multa.getEjemplar().getIdEjemplar());
            if (ejemplar.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            multa.setEjemplar(ejemplar.get());
        }
        if (multa.getMotivo() != null && multa.getMotivo().getIdMotivo() != null) {
            Optional<MotivoMulta> motivo = motivoMultaRepo.findById(multa.getMotivo().getIdMotivo());
            if (motivo.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            multa.setMotivo(motivo.get());
        }
        if (multa.getEstado() != null && multa.getEstado().getIdEstadoMulta() != null) {
            Optional<EstadoMulta> estado = estadoMultaRepo.findById(multa.getEstado().getIdEstadoMulta());
            if (estado.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            multa.setEstado(estado.get());
        }
        multa.setIdMulta(id);
        Multa multaActualizada = repo.save(multa);
        return ResponseEntity.ok(multaActualizada);
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Elimina una multa",
        description = "Remueve una multa del sistema por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Multa eliminada correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Multa no encontrada",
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
