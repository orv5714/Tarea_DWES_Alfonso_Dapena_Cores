package com.proyecto.ejercicio1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.proyecto.ejercicio1.Domain.Usuario;
import com.proyecto.ejercicio1.Services.GestionGeneroBd;
import com.proyecto.ejercicio1.Services.GestionLibros;
import com.proyecto.ejercicio1.Services.GestionUsuarios;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    GestionUsuarios gestionUsuarios;

    @Autowired
    GestionGeneroBd gestionGeneroBd;

    @Autowired
    GestionLibros gestionLibros;

    @GetMapping("/listadoUsuarios")
    public String listadoUsuarios(Model model) {
        model.addAttribute("listadoUsuarios", gestionUsuarios.obtenerUsuarios());
        return "/Usuario/ListadoUsuarios";
    }

    @GetMapping("/altaUsuario")
    public String altaUsuarios(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "/Usuario/AltaUsuario";
    }

    @PostMapping("/altaUsuario/envio")
    public String guardarUsuario(@ModelAttribute Usuario usuario, Model model) {

        if (gestionUsuarios.obtenerNombreUsuario(usuario.getNombreUsuario())) {
            model.addAttribute("errorNombre", "El nombre de usuario ya existe en el sistema!");
            return "/Usuario/AltaUsuario";
        }

        gestionUsuarios.añadirUsuario(usuario);
        return "redirect:/public/vistaExito";
    }

    @GetMapping("/borrarUsuario/{id}")
    public String borrarUsuario(@PathVariable Integer id, Model model) {
        gestionUsuarios.borrarUsuarioPorId(id);
        ;
        return "redirect:/public/vistaExito";
    }

    @GetMapping("/edicionUsuario")
    public String editarNombreUsuario(Model model) {
        Usuario usuarioConectado = gestionUsuarios.obtenerUsuarioConectado();
        model.addAttribute("usuario", usuarioConectado);
        return "Usuario/EdicionUsuario";
    }

    @PostMapping("/edicionUsuario/envio")
    public String guardarEdicion(@ModelAttribute Usuario usuarioEdicion) {
        Usuario usuarioConectado = gestionUsuarios.obtenerUsuarioConectado();
        usuarioConectado.setNombreUsuario(usuarioEdicion.getNombreUsuario());
        gestionUsuarios.añadirUsuario(usuarioConectado);
        return "redirect:/public/vistaExito";
    }

}
