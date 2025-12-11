package com.utp.tarea.controller;

import com.utp.tarea.model.Trabajador;
import com.utp.tarea.service.TrabajadorService;
import com.utp.tarea.validator.TrabajadorValidator;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class TrabajadorController {

    @Autowired
    private TrabajadorService trabajadorService;
    
    @Autowired
    private TrabajadorValidator trabajadorValidator;
    
    @InitBinder
    protected void initBinder(WebDataBinder binder) {
        binder.addValidators(trabajadorValidator);
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("contenido", "index");
        model.addAttribute("fragmento", "contenido");
        return "layout";
    }

    @GetMapping("/trabajadores")
    public String listarTrabajadores(Model model) {
        model.addAttribute("trabajadores", trabajadorService.obtenerTodos());
        model.addAttribute("contenido", "trabajadores");
        model.addAttribute("fragmento", "contenido");
        return "layout";
    }

    @GetMapping("/trabajadores/nuevo")
    public String nuevoTrabajador(Model model) {
        model.addAttribute("trabajador", new Trabajador());
        model.addAttribute("titulo", "Nuevo Trabajador");
        model.addAttribute("contenido", "nuevo");
        model.addAttribute("fragmento", "contenido");
        return "layout";
    }

    @PostMapping("/trabajadores/guardar")
    public String guardarTrabajador(@Valid @ModelAttribute Trabajador trabajador,
            BindingResult result,
            RedirectAttributes redirectAttrs,
            Model model) {
        
        if (result.hasErrors()) {
            model.addAttribute("titulo", trabajador.getId() == null ? "Nuevo Trabajador" : "Editar Trabajador");
            model.addAttribute("contenido", "nuevo");
            model.addAttribute("fragmento", "contenido");
            return "layout";
        }

        try {
            if (trabajador.getId() == null) {
                trabajadorService.guardar(trabajador);
                redirectAttrs.addFlashAttribute("mensaje", "Trabajador guardado correctamente");
                redirectAttrs.addFlashAttribute("tipo", "success");
            } else {
                trabajadorService.actualizar(trabajador.getId(), trabajador);
                redirectAttrs.addFlashAttribute("mensaje", "Trabajador actualizado correctamente");
                redirectAttrs.addFlashAttribute("tipo", "success");
            }
        } catch (IllegalArgumentException e) {
            model.addAttribute("trabajador", trabajador);
            model.addAttribute("error", e.getMessage());
            model.addAttribute("titulo", trabajador.getId() == null ? "Nuevo Trabajador" : "Editar Trabajador");
            model.addAttribute("contenido", "nuevo");
            model.addAttribute("fragmento", "contenido");
            return "layout";
        } catch (Exception e) {
            model.addAttribute("trabajador", trabajador);
            model.addAttribute("error", "Error inesperado al guardar: " + e.getMessage());
            model.addAttribute("titulo", trabajador.getId() == null ? "Nuevo Trabajador" : "Editar Trabajador");
            model.addAttribute("contenido", "nuevo");
            model.addAttribute("fragmento", "contenido");
            return "layout";
        }

        return "redirect:/trabajadores";
    }

    @GetMapping("/trabajadores/eliminar/{id}")
    public String eliminarTrabajador(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        try {
            trabajadorService.eliminar(id);
            redirectAttrs.addFlashAttribute("mensaje", "Trabajador eliminado correctamente");
            redirectAttrs.addFlashAttribute("tipo", "success");
        } catch (RuntimeException e) {
            redirectAttrs.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttrs.addFlashAttribute("tipo", "danger");
        }
        return "redirect:/trabajadores";
    }

    @GetMapping("/trabajadores/editar/{id}")
    public String editarTrabajador(@PathVariable Long id, Model model, RedirectAttributes redirectAttrs) {
        Optional<Trabajador> trabajadorOpt = trabajadorService.obtenerPorId(id);

        if (trabajadorOpt.isEmpty()) {
            redirectAttrs.addFlashAttribute("mensaje", "Trabajador no encontrado");
            redirectAttrs.addFlashAttribute("tipo", "warning");
            return "redirect:/trabajadores";
        }

        model.addAttribute("trabajador", trabajadorOpt.get());
        model.addAttribute("titulo", "Editar Trabajador");
        model.addAttribute("contenido", "nuevo");
        model.addAttribute("fragmento", "contenido");
        return "layout";
    }
    
    @GetMapping("/trabajadores/detalle/{id}")
    public String detalleTrabajador(@PathVariable Long id, Model model, RedirectAttributes redirectAttrs) {
        Optional<Trabajador> trabajadorOpt = trabajadorService.obtenerPorId(id);

        if (trabajadorOpt.isEmpty()) {
            redirectAttrs.addFlashAttribute("mensaje", "Trabajador no encontrado");
            redirectAttrs.addFlashAttribute("tipo", "warning");
            return "redirect:/trabajadores";
        }

        model.addAttribute("trabajador", trabajadorOpt.get());
        model.addAttribute("contenido", "detalle");
        model.addAttribute("fragmento", "contenido");
        return "layout";
    }
    
    @GetMapping("/trabajadores/buscar")
    public String buscarTrabajadores(@RequestParam(required = false) String nombre,
                                     @RequestParam(required = false) String rol,
                                     Model model) {
        if (nombre != null && !nombre.isEmpty()) {
            model.addAttribute("trabajadores", trabajadorService.buscarPorNombre(nombre));
        } else if (rol != null && !rol.isEmpty()) {
            model.addAttribute("trabajadores", trabajadorService.obtenerPorRol(rol));
        } else {
            model.addAttribute("trabajadores", trabajadorService.obtenerTodos());
        }
        
        model.addAttribute("contenido", "trabajadores");
        model.addAttribute("fragmento", "contenido");
        return "layout";
    }
}