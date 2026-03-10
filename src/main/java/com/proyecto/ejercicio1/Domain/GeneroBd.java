package com.proyecto.ejercicio1.Domain;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "idGenero")
@Entity
public class GeneroBd {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idGenero;
    private String nombreGeneroBd;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "generoBd", orphanRemoval = true)
    private List<Libro> libros = new ArrayList<>();

}
