package com.proyecto.ejercicio1.Repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.ejercicio1.Domain.GeneroBd;
import com.proyecto.ejercicio1.Domain.Libro;


public interface LibroRepository extends JpaRepository <Libro, Integer> {

    List<Libro> findByGeneroBd(GeneroBd generoBd);
    
    List<Libro> findByGeneroBdIdGenero(Integer idGenero);

    


}
