package com.proyecto.ejercicio1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.proyecto.ejercicio1.Domain.Rol;
import com.proyecto.ejercicio1.Domain.Usuario;
import com.proyecto.ejercicio1.Services.GestionUsuarios;

@SpringBootApplication
public class Main {

	public static void main(String[] args) {
		SpringApplication.run(Main.class, args);
	}

	@Bean
	CommandLineRunner iniData( GestionUsuarios usuarioGestion){
		return args -> {
			usuarioGestion.añadirUsuario(new Usuario(null,  "Alfonso",  "1234",  Rol.ADMIN));
		};

	}

}
