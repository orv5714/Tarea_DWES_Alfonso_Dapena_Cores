package com.proyecto.ejercicio1.Repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.ejercicio1.Domain.Libro;
import com.proyecto.ejercicio1.Domain.Usuario;
import com.proyecto.ejercicio1.Domain.Valoracion;
import java.util.List;


public interface ValoracionRepository extends JpaRepository<Valoracion, Integer> {   

    List<Valoracion> findByUsuario(Usuario usuario);

    List<Valoracion> findByLibro(Libro libro);    

    boolean existsByUsuarioAndLibro(Usuario usuario, Libro libro);


    



}
