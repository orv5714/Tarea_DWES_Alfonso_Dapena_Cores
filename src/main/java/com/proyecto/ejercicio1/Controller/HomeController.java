package com.proyecto.ejercicio1.Controller;

import java.time.LocalDate;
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
import org.springframework.web.bind.annotation.RequestParam;

import com.proyecto.ejercicio1.Domain.FormInfo;
import com.proyecto.ejercicio1.Domain.GeneroBd;
import com.proyecto.ejercicio1.Domain.Libro;

import com.proyecto.ejercicio1.Services.GestionGeneroBd;
import com.proyecto.ejercicio1.Services.GestionLibros;

@Controller
@RequestMapping("/public")
public class HomeController {

    @Autowired
    GestionLibros gestionLibros;

    @Autowired
    GestionGeneroBd gestionGeneroBd;

    

    @GetMapping("/")
    public String mostrarIndex(Model model) {
        model.addAttribute("fecha", LocalDate.now().getYear());
        return "Libro/home";
    }

    @GetMapping("/nosotros")
    public String quienesSomos() {
        return "Libro/nosotros";
    }
    
    @GetMapping("/contacto")
    public String mostrarFormulario(Model model) {
        model.addAttribute("formInfo", new FormInfo());
        return "/Contacto/formulario";
    }

    @PostMapping("/contacto/envio")
    public String resultadoFormulario(@Valid @ModelAttribute FormInfo formInfo, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "redirect:/public/contacto";
        }
        return "/Contacto/resultadoFormulario";
    }

    @GetMapping("/listadoLibros")
    public String listadoLibros(@RequestParam(required = false) String palabraClave, Model model) {
        model.addAttribute("ListadoLibros", gestionLibros.filtrarPorAutor(palabraClave));
        model.addAttribute("palabraClave", palabraClave);
        model.addAttribute("listadoGeneroBd", gestionGeneroBd.listarGeneroBd());
        return "Libro/ListadoLibros";
    }

    @GetMapping("/listadoLibrosDto")
    public String listadoLibrosDto(Model model) {
        model.addAttribute("listadoLibrosDto", gestionLibros.convertLibroToDto(gestionLibros.listarLibros()));
        return "Libro/ListadoLibrosDto";
    }

    @GetMapping("/findByGenero/{generoBd}")
    public String showFindByGen(@PathVariable GeneroBd generoBd, Model model) {
        model.addAttribute("ListadoLibros", gestionLibros.obtenerPorGeneroBd(generoBd));
        model.addAttribute("findForm", new Libro());
        model.addAttribute("generoSeleccionado", generoBd);
        return "Libro/ListadoLibros";
    }

    @GetMapping("/vistaExito")
    public String vistaExito() {
        return "VistaExito";
    }
    
    

   

   
    

    

}
