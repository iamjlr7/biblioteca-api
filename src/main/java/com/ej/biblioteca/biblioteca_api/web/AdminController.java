package com.ej.biblioteca.biblioteca_api.web;

import com.ej.biblioteca.biblioteca_api.model.*;
import com.ej.biblioteca.biblioteca_api.repo.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final EstudianteRepo estudianteRepo;
    private final LibroRepo libroRepo;
    private final AutorRepo autorRepo;
    private final EjemplarRepo ejemplarRepo;
    private final PrestamoRepo prestamoRepo;
    private final PrestamoItemRepo prestamoItemRepo;
    private final MultaRepo multaRepo;
    private final MotivoMultaRepo motivoMultaRepo;
    private final EstadoMultaRepo estadoMultaRepo;
    private final AuditoriaDevolucionesRepo auditoriaDevolucionesRepo;
    private final AuditoriaTituloLibroRepo auditoriaTituloLibroRepo;

    public AdminController(EstudianteRepo estudianteRepo, LibroRepo libroRepo, AutorRepo autorRepo,
                          EjemplarRepo ejemplarRepo, PrestamoRepo prestamoRepo, PrestamoItemRepo prestamoItemRepo,
                          MultaRepo multaRepo, MotivoMultaRepo motivoMultaRepo, EstadoMultaRepo estadoMultaRepo,
                          AuditoriaDevolucionesRepo auditoriaDevolucionesRepo, AuditoriaTituloLibroRepo auditoriaTituloLibroRepo) {
        this.estudianteRepo = estudianteRepo;
        this.libroRepo = libroRepo;
        this.autorRepo = autorRepo;
        this.ejemplarRepo = ejemplarRepo;
        this.prestamoRepo = prestamoRepo;
        this.prestamoItemRepo = prestamoItemRepo;
        this.multaRepo = multaRepo;
        this.motivoMultaRepo = motivoMultaRepo;
        this.estadoMultaRepo = estadoMultaRepo;
        this.auditoriaDevolucionesRepo = auditoriaDevolucionesRepo;
        this.auditoriaTituloLibroRepo = auditoriaTituloLibroRepo;
    }

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("estudiantesCount", estudianteRepo.count());
        model.addAttribute("librosCount", libroRepo.count());
        model.addAttribute("autoresCount", autorRepo.count());
        model.addAttribute("ejemplaresCount", ejemplarRepo.count());
        model.addAttribute("prestamosCount", prestamoRepo.count());
        model.addAttribute("multasCount", multaRepo.count());

        // Recent activities
        model.addAttribute("recentPrestamos", prestamoRepo.findTop5ByOrderByFechaPrestamoDesc());
        model.addAttribute("recentMultas", multaRepo.findTop5ByOrderByFechaMultaDesc());
        model.addAttribute("pendingPrestamos", prestamoRepo.findByEstado("Activo"));
        model.addAttribute("pendingMultas", multaRepo.findByEstadoIdEstadoMulta(1)); // Assuming 1 is "Pendiente"

        return "admin/dashboard";
    }

    // Estudiantes
    @GetMapping("/estudiantes")
    public String estudiantes(Model model) {
        model.addAttribute("estudiantes", estudianteRepo.findAll());
        model.addAttribute("estudiante", new Estudiante());
        return "admin/estudiantes";
    }

    @PostMapping("/estudiantes")
    public String crearEstudiante(@ModelAttribute Estudiante estudiante, RedirectAttributes redirectAttributes) {
        try {
            if (estudianteRepo.findByCodigo(estudiante.getCodigo()) != null) {
                redirectAttributes.addFlashAttribute("error", "El código ya existe");
                return "redirect:/admin/estudiantes";
            }
            estudianteRepo.save(estudiante);
            redirectAttributes.addFlashAttribute("success", "Estudiante creado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al crear estudiante: " + e.getMessage());
        }
        return "redirect:/admin/estudiantes";
    }

    @GetMapping("/estudiantes/editar/{id}")
    public String editarEstudiante(@PathVariable Integer id, Model model) {
        Estudiante estudiante = estudianteRepo.findById(id).orElse(null);
        if (estudiante == null) {
            return "redirect:/admin/estudiantes";
        }
        model.addAttribute("estudiante", estudiante);
        return "admin/estudiante-form";
    }

    @PostMapping("/estudiantes/editar/{id}")
    public String actualizarEstudiante(@PathVariable Integer id, @ModelAttribute Estudiante estudiante, RedirectAttributes redirectAttributes) {
        try {
            estudiante.setIdEstudiante(id);
            estudianteRepo.save(estudiante);
            redirectAttributes.addFlashAttribute("success", "Estudiante actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar estudiante: " + e.getMessage());
        }
        return "redirect:/admin/estudiantes";
    }

    @PostMapping("/estudiantes/eliminar/{id}")
    public String eliminarEstudiante(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            estudianteRepo.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Estudiante eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar estudiante: " + e.getMessage());
        }
        return "redirect:/admin/estudiantes";
    }

    // Libros
    @GetMapping("/libros")
    public String libros(Model model) {
        model.addAttribute("libros", libroRepo.findAll());
        model.addAttribute("libro", new Libro());
        return "admin/libros";
    }

    @PostMapping("/libros")
    public String crearLibro(@ModelAttribute Libro libro, RedirectAttributes redirectAttributes) {
        try {
            libroRepo.save(libro);
            redirectAttributes.addFlashAttribute("success", "Libro creado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al crear libro: " + e.getMessage());
        }
        return "redirect:/admin/libros";
    }

    @GetMapping("/libros/editar/{isbn}")
    public String editarLibro(@PathVariable String isbn, Model model) {
        Libro libro = libroRepo.findById(isbn).orElse(null);
        if (libro == null) {
            return "redirect:/admin/libros";
        }
        model.addAttribute("libro", libro);
        return "admin/libro-form";
    }

    @PostMapping("/libros/editar/{isbn}")
    public String actualizarLibro(@PathVariable String isbn, @ModelAttribute Libro libro, RedirectAttributes redirectAttributes) {
        try {
            libro.setIsbn(isbn);
            libroRepo.save(libro);
            redirectAttributes.addFlashAttribute("success", "Libro actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar libro: " + e.getMessage());
        }
        return "redirect:/admin/libros";
    }

    @PostMapping("/libros/eliminar/{isbn}")
    public String eliminarLibro(@PathVariable String isbn, RedirectAttributes redirectAttributes) {
        try {
            libroRepo.deleteById(isbn);
            redirectAttributes.addFlashAttribute("success", "Libro eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar libro: " + e.getMessage());
        }
        return "redirect:/admin/libros";
    }

    // Autores
    @GetMapping("/autores")
    public String autores(Model model) {
        model.addAttribute("autores", autorRepo.findAll());
        model.addAttribute("autor", new Autor());
        return "admin/autores";
    }

    @PostMapping("/autores")
    public String crearAutor(@ModelAttribute Autor autor, RedirectAttributes redirectAttributes) {
        try {
            autorRepo.save(autor);
            redirectAttributes.addFlashAttribute("success", "Autor creado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al crear autor: " + e.getMessage());
        }
        return "redirect:/admin/autores";
    }

    @GetMapping("/autores/editar/{id}")
    public String editarAutor(@PathVariable Integer id, Model model) {
        Autor autor = autorRepo.findById(id).orElse(null);
        if (autor == null) {
            return "redirect:/admin/autores";
        }
        model.addAttribute("autor", autor);
        return "admin/autor-form";
    }

    @PostMapping("/autores/editar/{id}")
    public String actualizarAutor(@PathVariable Integer id, @ModelAttribute Autor autor, RedirectAttributes redirectAttributes) {
        try {
            autor.setIdAutor(id);
            autorRepo.save(autor);
            redirectAttributes.addFlashAttribute("success", "Autor actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar autor: " + e.getMessage());
        }
        return "redirect:/admin/autores";
    }

    @PostMapping("/autores/eliminar/{id}")
    public String eliminarAutor(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            autorRepo.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Autor eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar autor: " + e.getMessage());
        }
        return "redirect:/admin/autores";
    }

    // Similar methods for other entities...
    // For brevity, I'll add placeholders for the remaining entities

    @GetMapping("/ejemplares")
    public String ejemplares(Model model) {
        model.addAttribute("ejemplares", ejemplarRepo.findAll());
        return "admin/ejemplares";
    }

    @GetMapping("/prestamos")
    public String prestamos(Model model) {
        model.addAttribute("prestamos", prestamoRepo.findAll());
        return "admin/prestamos";
    }

    @GetMapping("/multas")
    public String multas(Model model) {
        model.addAttribute("multas", multaRepo.findAll());
        return "admin/multas";
    }

    @GetMapping("/motivos-multa")
    public String motivosMulta(Model model) {
        model.addAttribute("motivos", motivoMultaRepo.findAll());
        model.addAttribute("motivo", new MotivoMulta());
        return "admin/motivos-multa";
    }

    @PostMapping("/motivos-multa")
    public String crearMotivoMulta(@ModelAttribute MotivoMulta motivo, RedirectAttributes redirectAttributes) {
        try {
            motivoMultaRepo.save(motivo);
            redirectAttributes.addFlashAttribute("success", "Motivo de multa creado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al crear motivo de multa: " + e.getMessage());
        }
        return "redirect:/admin/motivos-multa";
    }

    @GetMapping("/motivos-multa/editar/{id}")
    public String editarMotivoMulta(@PathVariable Integer id, Model model) {
        MotivoMulta motivo = motivoMultaRepo.findById(id).orElse(null);
        if (motivo == null) {
            return "redirect:/admin/motivos-multa";
        }
        model.addAttribute("motivo", motivo);
        return "admin/motivo-multa-form";
    }

    @PostMapping("/motivos-multa/editar/{id}")
    public String actualizarMotivoMulta(@PathVariable Integer id, @ModelAttribute MotivoMulta motivo, RedirectAttributes redirectAttributes) {
        try {
            motivo.setIdMotivo(id);
            motivoMultaRepo.save(motivo);
            redirectAttributes.addFlashAttribute("success", "Motivo de multa actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar motivo de multa: " + e.getMessage());
        }
        return "redirect:/admin/motivos-multa";
    }

    @PostMapping("/motivos-multa/eliminar/{id}")
    public String eliminarMotivoMulta(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            motivoMultaRepo.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Motivo de multa eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar motivo de multa: " + e.getMessage());
        }
        return "redirect:/admin/motivos-multa";
    }

    @GetMapping("/estados-multa")
    public String estadosMulta(Model model) {
        model.addAttribute("estados", estadoMultaRepo.findAll());
        model.addAttribute("estado", new EstadoMulta());
        return "admin/estados-multa";
    }

    @PostMapping("/estados-multa")
    public String crearEstadoMulta(@ModelAttribute EstadoMulta estado, RedirectAttributes redirectAttributes) {
        try {
            estadoMultaRepo.save(estado);
            redirectAttributes.addFlashAttribute("success", "Estado de multa creado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al crear estado de multa: " + e.getMessage());
        }
        return "redirect:/admin/estados-multa";
    }

    @GetMapping("/estados-multa/editar/{id}")
    public String editarEstadoMulta(@PathVariable Integer id, Model model) {
        EstadoMulta estado = estadoMultaRepo.findById(id).orElse(null);
        if (estado == null) {
            return "redirect:/admin/estados-multa";
        }
        model.addAttribute("estado", estado);
        return "admin/estado-multa-form";
    }

    @PostMapping("/estados-multa/editar/{id}")
    public String actualizarEstadoMulta(@PathVariable Integer id, @ModelAttribute EstadoMulta estado, RedirectAttributes redirectAttributes) {
        try {
            estado.setIdEstadoMulta(id);
            estadoMultaRepo.save(estado);
            redirectAttributes.addFlashAttribute("success", "Estado de multa actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar estado de multa: " + e.getMessage());
        }
        return "redirect:/admin/estados-multa";
    }

    @PostMapping("/estados-multa/eliminar/{id}")
    public String eliminarEstadoMulta(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            estadoMultaRepo.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Estado de multa eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar estado de multa: " + e.getMessage());
        }
        return "redirect:/admin/estados-multa";
    }

    @GetMapping("/auditorias-devoluciones")
    public String auditoriasDevoluciones(Model model) {
        model.addAttribute("auditorias", auditoriaDevolucionesRepo.findAll());
        return "admin/auditorias-devoluciones";
    }

    @GetMapping("/auditorias-titulos")
    public String auditoriasTitulos(Model model) {
        model.addAttribute("auditorias", auditoriaTituloLibroRepo.findAll());
        return "admin/auditorias-titulos";
    }
}
