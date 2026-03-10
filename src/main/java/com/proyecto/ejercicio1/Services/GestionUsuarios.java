package com.proyecto.ejercicio1.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.proyecto.ejercicio1.Domain.Usuario;
import com.proyecto.ejercicio1.Repositorio.UsuarioRepository;

@Service
public class GestionUsuarios {

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    public List<Usuario> obtenerUsuarios() {
        return usuarioRepository.findAll();

    }

    @SuppressWarnings("null")
    public Usuario obtenerPorIde(Integer id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public Usuario añadirUsuario(Usuario usuario) {
        String passCrypted = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(passCrypted);
        try {
            return usuarioRepository.save(usuario);
        } catch (DataIntegrityViolationException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Usuario editarUsuario(Usuario usuario) {
        String passCrypted = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(passCrypted);
        try {
            return usuarioRepository.save(usuario);
        } catch (DataIntegrityViolationException e) {
            e.printStackTrace();
            return null;
        }
    }

    @SuppressWarnings("null")
    public void borrarUsuario(Usuario usuario) {
        usuarioRepository.delete(usuario);
    }

    @SuppressWarnings("null")
    public void borrarUsuarioPorId(Integer id) {
        usuarioRepository.deleteById(id);
    }

    public Usuario obtenerUsuarioConectado() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!(authentication instanceof AnonymousAuthenticationToken)) {
            String nombreUsuarioContectado = authentication.getName();
            return usuarioRepository.findByNombreUsuario(nombreUsuarioContectado);
        }
        return null;
    }

    public boolean obtenerNombreUsuario(String nombre) {
        Usuario usuarioRegistrado = usuarioRepository.findByNombreUsuario(nombre);
        if (usuarioRegistrado != null) {
            return true;
        }
        return false;
    }

}
