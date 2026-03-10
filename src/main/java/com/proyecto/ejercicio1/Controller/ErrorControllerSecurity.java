package com.proyecto.ejercicio1.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ErrorControllerSecurity {

   @GetMapping("/accessError")
    public String errorAcceso() {
        return "Excepcion/ErrorAcceso";
    }

    

    
}
