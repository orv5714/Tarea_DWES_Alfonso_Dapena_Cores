package com.proyecto.ejercicio1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.proyecto.ejercicio1.Domain.Usuario;
import com.proyecto.ejercicio1.Domain.Valoracion;
import com.proyecto.ejercicio1.Exception.LibroNoEncontradoException;
import com.proyecto.ejercicio1.Exception.UsuarioNoEncontradoException;
import com.proyecto.ejercicio1.Exception.ValoracionDuplicadaException;
import com.proyecto.ejercicio1.Services.GestionLibros;
import com.proyecto.ejercicio1.Services.GestionUsuarios;
import com.proyecto.ejercicio1.Services.GestionValoracion;

@Controller
@RequestMapping("/valoracion")
public class ValoracionController {

    @Autowired
    GestionLibros gestionLibros;

    @Autowired
    GestionUsuarios gestionUsuarios;

    @Autowired
    GestionValoracion gestionValoracion;

    @GetMapping("/listadoValoraciones")
    public String mostrarIndex(Model model) {
        model.addAttribute("listadoValoraciones", gestionValoracion.listadoValoracion());
        return "Valoracion/ListadoValoraciones";
    }

    @GetMapping("/nuevaValoracion")
    public String mostrarFormulario(Model model) {
        model.addAttribute("nuevaValoracion", new Valoracion());
        model.addAttribute("listadoLibros", gestionLibros.listarLibros());
        model.addAttribute("listadoUsuarios", gestionUsuarios.obtenerUsuarios());
        return "/Valoracion/AltaValoracion";
    }

    @PostMapping("/nuevaValoracion/envio")
    public String resultadoFormulario(@Valid @ModelAttribute Valoracion nuevaValoracion,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "redirect:/valoracion/nuevaValoracion";
        }

        Usuario usuario = gestionUsuarios.obtenerUsuarioConectado();
        nuevaValoracion.setUsuario(usuario);
        gestionValoracion.crearValoracion(nuevaValoracion);

        return "redirect:/public/vistaExito";
    }

    @GetMapping("/borrarValoracion/{id}")
    public String borrarLibro(@PathVariable Integer id, Model model) {
        gestionValoracion.borrarValoracionPorId(id);
        return "redirect:/public/vistaExito";
    }

    @GetMapping("/libro/{id}")
    public String listadoValoracionLibro(@PathVariable Integer id, Model model) {
        // en este GetMapping recibiré un id de un libro y podremos listar una vista
        // donde se recoge un listado con todas las valoraciones que han hecho los
        // usuarios de ese libro
        model.addAttribute("listadoValoraciones", gestionValoracion.listadoValoracionPorIdLibro(id));

        return "/Valoracion/ListadoValoraciones";
    }

    @ExceptionHandler(UsuarioNoEncontradoException.class)
    public String errorUsuarioNoEncontrado(UsuarioNoEncontradoException ex, Model model) {
        model.addAttribute("mensajeError", ex.getMessage());
        return "Excepcion/UsuarioNoEncontrado";
    }

    @ExceptionHandler(LibroNoEncontradoException.class)
    public String errorLibroNoEncontrado(LibroNoEncontradoException ex, Model model) {
        model.addAttribute("mensajeError", ex.getMessage());
        return "Excepcion/LibroNoEncontrado";
    }

    @ExceptionHandler(ValoracionDuplicadaException.class)
    public String errorValoracionDuplicada(ValoracionDuplicadaException ex, Model model) {
        model.addAttribute("mensajeError", ex.getMessage());
        return "Excepcion/ValoracionDuplicada";
    }

}
