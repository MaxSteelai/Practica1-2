// ========== 8. CONTROLADOR BIBLIOTECA ==========
// src/main/java/com/biblioteca/controller/BibliotecaController.java
package com.biblioteca.controller;

import com.biblioteca.model.Biblioteca;
import com.biblioteca.model.Usuario;
import com.biblioteca.service.BibliotecaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
        import jakarta.servlet.http.HttpSession;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/bibliotecas")
public class BibliotecaController {

    @Autowired
    private BibliotecaService bibliotecaService;

    private Usuario obtenerUsuarioLogueado(HttpSession session) {
        return (Usuario) session.getAttribute("usuarioLogueado");
    }

    @GetMapping
    public String listar(HttpSession session, Model model) {
        Usuario usuario = obtenerUsuarioLogueado(session);
        if (usuario == null) {
            return "redirect:/login";
        }

        List<Biblioteca> bibliotecas = bibliotecaService.listarPorUsuario(usuario.getId());
        model.addAttribute("bibliotecas", bibliotecas);
        model.addAttribute("usuario", usuario);
        return "bibliotecas/listado";
    }

    @GetMapping("/nuevo")
    public String nuevoForm(HttpSession session, Model model) {
        Usuario usuario = obtenerUsuarioLogueado(session);
        if (usuario == null) {
            return "redirect:/login";
        }

        model.addAttribute("biblioteca", new Biblioteca());
        model.addAttribute("usuario", usuario);
        return "bibliotecas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Biblioteca biblioteca, HttpSession session) {
        Usuario usuario = obtenerUsuarioLogueado(session);
        if (usuario == null) {
            return "redirect:/login";
        }

        biblioteca.setUsuarioId(usuario.getId());
        bibliotecaService.guardar(biblioteca);
        return "redirect:/bibliotecas";
    }

    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Long id, HttpSession session, Model model) {
        Usuario usuario = obtenerUsuarioLogueado(session);
        if (usuario == null) {
            return "redirect:/login";
        }

        Optional<Biblioteca> biblioteca = bibliotecaService.buscarPorId(id);
        if (biblioteca.isPresent() && biblioteca.get().getUsuarioId().equals(usuario.getId())) {
            model.addAttribute("biblioteca", biblioteca.get());
            model.addAttribute("usuario", usuario);
            return "bibliotecas/formulario";
        }

        return "redirect:/bibliotecas";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, HttpSession session) {
        Usuario usuario = obtenerUsuarioLogueado(session);
        if (usuario == null) {
            return "redirect:/login";
        }

        Optional<Biblioteca> biblioteca = bibliotecaService.buscarPorId(id);
        if (biblioteca.isPresent() && biblioteca.get().getUsuarioId().equals(usuario.getId())) {
            bibliotecaService.eliminar(id);
        }

        return "redirect:/bibliotecas";
    }
}