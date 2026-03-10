package com.proyecto.ejercicio1.Repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.ejercicio1.Domain.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{

    Usuario findByNombreUsuario(String nombre);
    
    

}
