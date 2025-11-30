package com.pasteleria.usuario_service.config;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pasteleria.usuario_service.entidades.LoginResponse;
import com.pasteleria.usuario_service.entidades.Usuario;
import com.pasteleria.usuario_service.repository.UsuarioRepository;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    public LoginResponse login(String correo, String pass){
        LoginResponse response = new LoginResponse();

        Optional<Usuario> usuario = usuarioRepository.findByCorreoAndPass(correo, pass);

        if (usuario.isPresent()) {
            response.setSuccess(true);
            response.setMessage("Login exitoso");
            response.setUsuario(usuario.get());
        } else {
            response.setSuccess(false);
            response.setMessage("Correo o contraseña incorrectos");
        }

        return response;

    }
}
