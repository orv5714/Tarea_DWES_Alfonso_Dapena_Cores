package com.proyecto.ejercicio1.Services;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.proyecto.ejercicio1.Domain.GeneroBd;
import com.proyecto.ejercicio1.Domain.Libro;
import com.proyecto.ejercicio1.Dto.LibroDto;
import com.proyecto.ejercicio1.Exception.DatosInvalidosLibroException;
import com.proyecto.ejercicio1.Repositorio.LibroRepository;

@Service
@Primary
public class GestionLibrosImplBd implements GestionLibros {

    @Autowired
    LibroRepository listadoLibros;

    @Autowired
    ModelMapper modelMapper;

    @Override
    public List<Libro> listarLibros() {
        return listadoLibros.findAll();
    }

    @SuppressWarnings("null")
    @Override
    public void borrarLibroPorId(Integer id) {
        listadoLibros.deleteById(id);

    }

    @SuppressWarnings("null")
    @Override
    public void eliminarLibro(Libro libro) {
        listadoLibros.delete(libro);
    }

    @SuppressWarnings("null")
    @Override
    public Libro obtenerporId(Integer id) {
        return listadoLibros.findById(id).orElse(null);
    }

    /*
     * @Override
     * public Libro añadir(Libro libro) {
     * libro.setFechaAlta(LocalDate.now());
     * return listadoLibros.save(libro);
     * }
     */

    @Override
    public Libro añadir(Libro libro) {
        if (libro.getTitulo() == null || libro.getTitulo().isBlank() ||
                libro.getAutor() == null || libro.getAutor().isBlank() ||
                libro.getAnio() == null || libro.getAnio().isBlank() || libro.getIdioma() == null || libro.getGeneroBd() == null || libro.getSinopsis() == null || libro.getSinopsis().isBlank()) {
            throw new DatosInvalidosLibroException("Revisa los campos del formulario. Recuerda que no pueden estar en blanco");
        }
        libro.setFechaAlta(LocalDate.now());
        return listadoLibros.save(libro);
    }

    @Override
    public List<Libro> filtrarPorAutor(String palabraClave) {
        if (palabraClave == null || palabraClave.isEmpty()) {
            return listadoLibros.findAll();
        }
        String filtro = palabraClave.trim().toLowerCase();
        List<Libro> filtrados = new ArrayList<>();
        for (Libro libro : listadoLibros.findAll()) {
            String autor = libro.getAutor().toLowerCase();
            if (autor.contains(filtro)) {
                filtrados.add(libro);
            }
        }
        return filtrados;
    }

    @SuppressWarnings("null")
    @Override
    public Libro actualizar(Libro libro) {
        listadoLibros.save(libro);
        return libro;
    }

    @Override
    public List<LibroDto> convertLibroToDto(List<Libro> listadoLibros) {
        List<LibroDto> listadoLibroDtos = new ArrayList<>();
        for (Libro libro : listadoLibros) {
            listadoLibroDtos.add(modelMapper.map(libro, LibroDto.class));
        }
        return listadoLibroDtos;
    }

    @Override
    public List<Libro> obtenerPorGeneroBdId(Integer idGeneroBd) {
        List<Libro> listadoLibroGeneroBd = new ArrayList<>();
        for (Libro libro : listadoLibros.findAll()) {
            if (libro.getGeneroBd().getIdGenero() == idGeneroBd) {
                listadoLibroGeneroBd.add(libro);
            }
        }
        return listadoLibroGeneroBd;
    }

    @Override
    public List<Libro> obtenerPorGeneroBd(GeneroBd nombreGeneroBd) {
        List<Libro> listadoLibroGeneroBd = new ArrayList<>();
        for (Libro libro : listadoLibros.findAll()) {
            if (libro.getGeneroBd().equals(nombreGeneroBd)) {
                listadoLibroGeneroBd.add(libro);
            }
        }
        return listadoLibroGeneroBd;
    }

}
