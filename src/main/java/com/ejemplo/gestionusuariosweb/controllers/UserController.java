
package com.ejemplo.gestionusuariosweb.controllers;

import com.ejemplo.gestionusuariosweb.entities.User;
import com.ejemplo.gestionusuariosweb.services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String listarUsuarios(Model model) {
        model.addAttribute("usuarios", userService.getAllUsers());
        return "listar";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevoUsuario(Model model) {
        model.addAttribute("usuario", new User());
        return "formulario";
    }

    @PostMapping("/guardar")
    public String guardarUsuario(@ModelAttribute("usuario") User usuario) {
        userService.saveUser(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/editar/{id}")
    public String editarUsuario(@PathVariable Long id, Model model) {
        User usuario = userService.getUserById(id).orElseThrow();
        model.addAttribute("usuario", usuario);
        return "formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/usuarios";
    }
}
