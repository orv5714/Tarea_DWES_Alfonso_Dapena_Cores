package com.proyecto.ejercicio1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.proyecto.ejercicio1.Domain.Rol;
import com.proyecto.ejercicio1.Domain.Usuario;
import com.proyecto.ejercicio1.Services.GestionUsuarios;

@Controller
public class LoginController {

    @Autowired
    GestionUsuarios gestionUsuarios;

    @GetMapping("/signin")
    public String showLogin() {
        return "Login/signinView";
    }

    @GetMapping("/signout")
    public String showLogout() {
        return "Login/signoutView";
    }

    @GetMapping("/registro")
    public String altaUsuarios(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "Login/AltaRegistro";
    }

    @PostMapping("/registro/envio")
    public String guardarUsuario(@ModelAttribute Usuario usuario, Model model) {

        if (gestionUsuarios.obtenerNombreUsuario(usuario.getNombreUsuario())) {
            model.addAttribute("errorNombre", "El nombre de usuario ya existe en el sistema!");
            return "/Login/AltaRegistro";
        }
        usuario.setRol(Rol.USER);

        gestionUsuarios.añadirUsuario(usuario);
        return "redirect:/public/vistaExito";
    }

}
