
package com.kim.skynet.config;

import com.kim.skynet.model.Usuario;
import com.kim.skynet.repository.UsuarioRepository;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalControllerAdvice {

    private final UsuarioRepository usuarioRepository;

    public GlobalControllerAdvice(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

     @ModelAttribute("usuarioLogueado")
    public Usuario usuarioLogueado(Authentication auth) {

        if (auth == null) return null;

        return usuarioRepository.findByCorreo(auth.getName()).orElse(null);
    }

}
