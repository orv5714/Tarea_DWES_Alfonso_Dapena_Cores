package com.proyecto.ejercicio1.Services;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.ejercicio1.Domain.GeneroBd;
import com.proyecto.ejercicio1.Domain.Libro;
import com.proyecto.ejercicio1.Dto.LibroDto;

//implementación cuando los libros se guardaban en memoria ArrayList
@Service
public class GestionLibrosImpl implements GestionLibros {

    List<Libro> listadoLibros = new ArrayList<>();

    @Autowired
    ModelMapper modelMapper;

    @Override
    public List<Libro> listarLibros() {
        return listadoLibros;
    }

    @Override
    public void borrarLibroPorId(Integer id) {
        for (Libro libro : listadoLibros) {
            if (libro.getId() == (id)) {
                listadoLibros.remove(libro);
                break;
            }
        }
    }

    @Override
    public void eliminarLibro(Libro libro) {
        listadoLibros.remove(libro);
    }

    @Override
    public Libro obtenerporId(Integer id) {
        for (Libro libro : listadoLibros) {
            if (libro.getId() == (id)) {
                return libro;
            }
        }
        return null;
    }

    @Override
    public Libro añadir(Libro libro) {
        libro.setFechaAlta(LocalDate.now());
        listadoLibros.add(libro);
        return libro;
    }

    @Override
    public List<Libro> filtrarPorAutor(String palabraClave) {
        if (palabraClave == null || palabraClave.isEmpty()) {
            return listadoLibros;
        }
        String filtro = palabraClave.trim().toLowerCase();
        List<Libro> filtrados = new ArrayList<>();
        for (Libro libro : listadoLibros) {
            String autor = libro.getAutor().toLowerCase();
            if (autor.contains(filtro)) {
                filtrados.add(libro);
            }
        }
        return filtrados;
    }

    @Override
    public Libro actualizar(Libro libro) {
        int pos = listadoLibros.indexOf(libro);
        if (pos == -1) {
            return null;
        }
        listadoLibros.set(pos, libro);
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
        for (Libro libro : listadoLibros) {
            if (libro.getGeneroBd().getIdGenero() == idGeneroBd) {
                listadoLibroGeneroBd.add(libro);
            }
        }
        return listadoLibroGeneroBd;
    }

    @Override
    public List<Libro> obtenerPorGeneroBd(GeneroBd nombreGeneroBd) {
        List<Libro> listadoLibroGeneroBd = new ArrayList<>();
        for (Libro libro : listadoLibros) {
            if (libro.getGeneroBd().equals(nombreGeneroBd)) {
                listadoLibroGeneroBd.add(libro);
            }
        }
        return listadoLibroGeneroBd;
    }

}
