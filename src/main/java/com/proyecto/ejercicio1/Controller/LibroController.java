package com.proyecto.ejercicio1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.proyecto.ejercicio1.Domain.Libro;
import com.proyecto.ejercicio1.Exception.DatosInvalidosLibroException;
import com.proyecto.ejercicio1.Services.GestionGeneroBd;
import com.proyecto.ejercicio1.Services.GestionLibros;
import com.proyecto.ejercicio1.Services.GestionValoracion;

@Controller
public class LibroController {

    @Autowired
    GestionLibros gestionLibros;

    @Autowired
    GestionGeneroBd gestionGeneroBd;

    @Autowired
    GestionValoracion gestionValoracion;

    @GetMapping("/altaLibro")
    public String altaLibro(Model model) {
        model.addAttribute("libroForm", new Libro());
        model.addAttribute("listadoGeneroDb", gestionGeneroBd.listarGeneroBd());
        return "Libro/AltaLibro";
    }

    @PostMapping("/altaLibro/Submit")
    public String altaLibroSubmit(Libro libroForm) {
        gestionLibros.añadir(libroForm);
        return "redirect:/public/vistaExito";
    }

    @GetMapping("/editarLibro/{id}")
    public String editarLibro(@PathVariable Integer id, Model model) {
        model.addAttribute("libroEdicion", gestionLibros.obtenerporId(id));
        model.addAttribute("listadoGeneroDb", gestionGeneroBd.listarGeneroBd());
        return "Libro/EditarLibro";
    }

    @PostMapping("/editarLibro/Submit")
    public String editarLibroSubmit(Libro libroEdicion) {
        gestionLibros.actualizar(libroEdicion);

        return "redirect:/public/vistaExito";
    }

    @GetMapping("/borrarLibro/{id}")
    public String borrarLibro(@PathVariable Integer id, Model model) {
        gestionLibros.borrarLibroPorId(id);
        return "redirect:/public/vistaExito";
    }

    @GetMapping("/vistaLibro/{id}")
    public String vistaLibro(@PathVariable Integer id, Model model) {
        model.addAttribute("vistaLibro", gestionLibros.obtenerporId(id));

        model.addAttribute("promedio", gestionValoracion.promedioValoracion(id));
        return "Libro/VistaLibro";
    }

    @ExceptionHandler(DatosInvalidosLibroException.class)
    public String errorDatosLibro(DatosInvalidosLibroException excep, Model model) {
        model.addAttribute("mensajeError", excep.getMessage());
        return "Excepcion/DatosInvalidosLibro";
    }

}
