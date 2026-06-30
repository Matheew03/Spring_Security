package com.itsqmet.seguridad_mathew.service;

import com.itsqmet.seguridad_mathew.model.Usuario;
import com.itsqmet.seguridad_mathew.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public List<Usuario> obtenerTodos() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> obtenerPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    public Optional<String> registrar(Usuario usuario) {

        if (usuarioRepository.existByUsername(usuario.getUsername())) {
            return Optional.of("El username ya está registrado");
        }


        String passwordHasheado = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(passwordHasheado);

        usuarioRepository.save(usuario);
        return Optional.empty();
    }

    public boolean eliminar(Long id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
