package com.pasteleria.usuario_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pasteleria.usuario_service.entidades.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario,Long> {
    Optional<Usuario> findByCorreoAndPass(String correo, String pass);
}
