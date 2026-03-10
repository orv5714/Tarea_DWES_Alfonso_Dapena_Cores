package com.proyecto.ejercicio1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.proyecto.ejercicio1.Domain.GeneroBd;
import com.proyecto.ejercicio1.Services.GestionGeneroBd;
import com.proyecto.ejercicio1.Services.GestionLibros;


@Controller
@RequestMapping("/generoBd")
public class GeneroBdController {

    @Autowired

    GestionLibros gestionLibros;

    @Autowired
    GestionGeneroBd gestionGeneroBd;

    @GetMapping("/listadoGeneroBd")
    public String mostrarGeneroBd(Model model) {
        model.addAttribute("listadoGeneroBd", gestionGeneroBd.listarGeneroBd());
        return "/GeneroBd/ListadoGeneroBd";
    }

    @GetMapping("/altaGeneroBd")
    public String altaGeneroBd(Model model) {
        model.addAttribute("generoBd", new GeneroBd());
        return "/GeneroBd/AltaGeneroBd";
    }

       

    @PostMapping("/altaGeneroBd/envio")
    public String altaGeneroBdEnvio(@Valid @ModelAttribute GeneroBd generoBd, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "redirect:/generoBd";
        }
        gestionGeneroBd.añadirGeneroBd(generoBd);
        return "redirect:/public/vistaExito";
    }

   
    @GetMapping("/editarGeneroBd/{id}")
    public String editarGeneroBd(@PathVariable Integer id, Model model) {
        model.addAttribute("generoBdEdicion", gestionGeneroBd.ListarGeneroBdPorId(id));
        return "GeneroBd/EditarGeneroBd";
    }

    @PostMapping("/editarGeneroBd/Submit")
    public String editarGeneroBd(GeneroBd generoBd) {
        gestionGeneroBd.actualizarGeneroBd(generoBd);
        return "redirect:/public/vistaExito";
    }

    @GetMapping("/borrarGeneroBd/{id}")
    public String borrarGeneroBd(@PathVariable Integer id, Model model) {
       gestionGeneroBd.eliminarGeneroBdPorId(id);
        return "redirect:/public/vistaExito";
    }

    

}
