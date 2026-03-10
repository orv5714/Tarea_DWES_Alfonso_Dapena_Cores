package com.proyecto.ejercicio1.Domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "idUsuario")
@Entity

public class Usuario {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)    
    private Integer idUsuario;

    @Column(unique=true)
    private String nombreUsuario;
    private String password;
    private Rol rol;
    

}
