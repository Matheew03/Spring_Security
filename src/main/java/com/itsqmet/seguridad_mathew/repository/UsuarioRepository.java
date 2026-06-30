package com.itsqmet.seguridad_mathew.repository;

import com.itsqmet.seguridad_mathew.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUsername(String username);

    boolean existByUsername(String username);

    boolean existByEmail(String email);

}
