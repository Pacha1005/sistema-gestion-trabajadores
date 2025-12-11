package com.utp.tarea.controller;

import com.utp.tarea.model.User;
import com.utp.tarea.service.UserService;
import com.utp.tarea.validator.UserValidator;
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
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String listarUsuarios(Model model) {
        model.addAttribute("users", userService.obtenerTodos());
        model.addAttribute("contenido", "users");
        model.addAttribute("fragmento", "contenido");
        return "layout";
    }

    @GetMapping("/nuevo")
    public String nuevoUsuario(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("titulo", "Nuevo Usuario");
        model.addAttribute("contenido", "nuevo-user");
        model.addAttribute("fragmento", "contenido");
        return "layout";
    }

    @PostMapping("/guardar")
    public String guardarUsuario(@Valid @ModelAttribute User user,
            BindingResult result,
            RedirectAttributes redirectAttrs,
            Model model) {
        
        if (result.hasErrors()) {
            model.addAttribute("titulo", user.getId() == null ? "Nuevo Usuario" : "Editar Usuario");
            model.addAttribute("contenido", "nuevo-user");
            model.addAttribute("fragmento", "contenido");
            return "layout";
        }

        try {
            if (user.getId() == null) {
                // Nuevo usuario
                userService.guardar(user);
                redirectAttrs.addFlashAttribute("mensaje", "Usuario creado correctamente");
                redirectAttrs.addFlashAttribute("tipo", "success");
            } else {
                // Actualizar usuario existente
                userService.actualizar(user.getId(), user);
                redirectAttrs.addFlashAttribute("mensaje", "Usuario actualizado correctamente");
                redirectAttrs.addFlashAttribute("tipo", "success");
            }
        } catch (IllegalArgumentException e) {
            // Error de validación (username o email duplicado)
            model.addAttribute("error", e.getMessage());
            model.addAttribute("titulo", user.getId() == null ? "Nuevo Usuario" : "Editar Usuario");
            model.addAttribute("contenido", "nuevo-user");
            model.addAttribute("fragmento", "contenido");
            return "layout";
        } catch (Exception e) {
            // Otros errores
            redirectAttrs.addFlashAttribute("mensaje", "Error al guardar usuario: " + e.getMessage());
            redirectAttrs.addFlashAttribute("tipo", "danger");
            return "redirect:/users";
        }

        return "redirect:/users";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        try {
            userService.eliminar(id);
            redirectAttrs.addFlashAttribute("mensaje", "Usuario eliminado correctamente");
            redirectAttrs.addFlashAttribute("tipo", "success");
        } catch (RuntimeException e) {
            redirectAttrs.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttrs.addFlashAttribute("tipo", "danger");
        }
        return "redirect:/users";
    }

    @GetMapping("/editar/{id}")
    public String editarUsuario(@PathVariable Long id, Model model, RedirectAttributes redirectAttrs) {
        Optional<User> userOpt = userService.obtenerPorId(id);

        if (userOpt.isEmpty()) {
            redirectAttrs.addFlashAttribute("mensaje", "Usuario no encontrado");
            redirectAttrs.addFlashAttribute("tipo", "warning");
            return "redirect:/users";
        }

        model.addAttribute("user", userOpt.get());
        model.addAttribute("titulo", "Editar Usuario");
        model.addAttribute("contenido", "nuevo-user");
        model.addAttribute("fragmento", "contenido");
        return "layout";
    }

    @GetMapping("/detalle/{id}")
    public String detalleUsuario(@PathVariable Long id, Model model, RedirectAttributes redirectAttrs) {
        Optional<User> userOpt = userService.obtenerPorId(id);

        if (userOpt.isEmpty()) {
            redirectAttrs.addFlashAttribute("mensaje", "Usuario no encontrado");
            redirectAttrs.addFlashAttribute("tipo", "warning");
            return "redirect:/users";
        }

        model.addAttribute("user", userOpt.get());
        model.addAttribute("contenido", "detalle-user");
        model.addAttribute("fragmento", "contenido");
        return "layout";
    }
}