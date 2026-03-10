package com.proyecto.ejercicio1.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.ejercicio1.Domain.GeneroBd;
import com.proyecto.ejercicio1.Repositorio.GeneroBdRepository;

@Service
public class GestionGeneroBd {

    @Autowired
    GeneroBdRepository generoBdRepository;

    public List<GeneroBd> listarGeneroBd() {
        return generoBdRepository.findAll();
    }

    @SuppressWarnings("null")
    public GeneroBd ListarGeneroBdPorId(Integer idGenero) {
        return generoBdRepository.findById(idGenero).orElse(null);
    }

    @SuppressWarnings("null")
    public GeneroBd añadirGeneroBd(GeneroBd generoBd) {
        return generoBdRepository.save(generoBd);
    }

    @SuppressWarnings("null")
    public GeneroBd actualizarGeneroBd(GeneroBd generoBd) {
        return generoBdRepository.save(generoBd);

    }

    @SuppressWarnings("null")
    public void eliminarGeneroBd(GeneroBd generoBd) {
        generoBdRepository.delete(generoBd);
    }

    @SuppressWarnings("null")
    public void eliminarGeneroBdPorId(Integer idGenero) {
        generoBdRepository.deleteById(idGenero);
    }

}
