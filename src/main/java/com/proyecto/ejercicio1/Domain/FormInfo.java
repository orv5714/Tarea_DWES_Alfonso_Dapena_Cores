package com.proyecto.ejercicio1.Domain;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class FormInfo {

    @Size(min =3, max=50)    
    private String nombre;

    private String email;
    private String tipoContacto;

    
    private String comentario;
    
    private boolean condicion;
   
    

}
