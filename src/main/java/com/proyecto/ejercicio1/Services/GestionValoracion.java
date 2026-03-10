package com.proyecto.ejercicio1.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.ejercicio1.Domain.Libro;
import com.proyecto.ejercicio1.Domain.Usuario;
import com.proyecto.ejercicio1.Domain.Valoracion;
import com.proyecto.ejercicio1.Exception.LibroNoEncontradoException;
import com.proyecto.ejercicio1.Exception.UsuarioNoEncontradoException;
import com.proyecto.ejercicio1.Exception.ValoracionDuplicadaException;
import com.proyecto.ejercicio1.Repositorio.LibroRepository;
import com.proyecto.ejercicio1.Repositorio.UsuarioRepository;
import com.proyecto.ejercicio1.Repositorio.ValoracionRepository;

@Service

public class GestionValoracion {

    @Autowired
    ValoracionRepository valoracionRepository;

    @Autowired
    LibroRepository libroRepository;

    @Autowired
    UsuarioRepository usuarioRepository;

    @SuppressWarnings("null")
    public Valoracion crearValoracion(Valoracion nuevaValoracion) {

    if (nuevaValoracion.getUsuario() == null ||
        nuevaValoracion.getUsuario().getIdUsuario() == null) {

        throw new UsuarioNoEncontradoException("Debe seleccionar un usuario para realizar la valoración");
    }

    if (nuevaValoracion.getLibro() == null ||
        nuevaValoracion.getLibro().getId() == null) {

        throw new LibroNoEncontradoException("Debe seleccionar un libro para realizar la valoración");
    }

    Usuario usuarioV = usuarioRepository.findById(nuevaValoracion.getUsuario().getIdUsuario())
            .orElseThrow(() -> new UsuarioNoEncontradoException("El usuario no está registrado en la aplicación"));

    Libro libroV = libroRepository.findById(nuevaValoracion.getLibro().getId())
            .orElseThrow(() -> new LibroNoEncontradoException("El libro no está disponible en nuestro catálogo"));

    if (valoracionRepository.existsByUsuarioAndLibro(usuarioV, libroV)) {
        throw new ValoracionDuplicadaException("Este usuario ya ha valorado este libro");
    }

    nuevaValoracion.setUsuario(usuarioV);
    nuevaValoracion.setLibro(libroV);

    return valoracionRepository.save(nuevaValoracion);
}


    @SuppressWarnings("null")
    public void borrarValoracion(Valoracion valoracion) {
        valoracionRepository.delete(valoracion);
    }

    @SuppressWarnings("null")
    public void borrarValoracionPorId(Integer id) {
        valoracionRepository.deleteById(id);
    }

    public List<Valoracion> listadoValoracion() {
        return valoracionRepository.findAll();
    }

    @SuppressWarnings("null")

    public List<Valoracion> listadoValoracionPorIdLibro(Integer idLibro) {
        // en este método paso el id de un libro y obtengo un listado de las
        // valoraciones de ese libro, donde figuran los usuarios que han valorado el
        // libro, la puntuacion, los comentarios y el id de la valoracion
        Libro libro = libroRepository.findById(idLibro)
                .orElseThrow(() -> new LibroNoEncontradoException("El libro ya no se encuentra en nuestro catálogo"));
        return valoracionRepository.findByLibro(libro);

    }

    public double promedioValoracion(Integer idLibro) {
        int contador = 0;
        Double promedio = 0.00;
        List<Valoracion> listadoValoracionLibro = listadoValoracionPorIdLibro(idLibro);
        for (Valoracion valoracion : listadoValoracionLibro) {
            if (valoracion.getLibro().getId() == idLibro) {
                contador++;
                promedio = promedio + valoracion.getPuntuacion();
            }
        }
        promedio = Math.round((promedio / contador) * 100.0) / 100.0;
        return promedio;

    }

}
