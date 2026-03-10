package com.proyecto.ejercicio1.Services;

import java.util.List;

import com.proyecto.ejercicio1.Domain.GeneroBd;
import com.proyecto.ejercicio1.Domain.Libro;
import com.proyecto.ejercicio1.Dto.LibroDto;

public interface GestionLibros {
 List<Libro> listarLibros();
 
 void borrarLibroPorId(Integer id);
 void eliminarLibro(Libro libro);
 Libro obtenerporId(Integer id);
 Libro añadir(Libro libro);
 

 public List<Libro> filtrarPorAutor(String palabraClave); 

 //public List<Libro> buscarPorGenero(Genero genero);  metodo cuando los libros se guardaban en un ArrayList en memoria;

 public Libro actualizar(Libro libro);

 public List<LibroDto> convertLibroToDto(List<Libro> listaLibro);

 public List<Libro> obtenerPorGeneroBdId(Integer idGeneroBd);
 public List<Libro> obtenerPorGeneroBd(GeneroBd nombreGeneroBd);
    
} 
