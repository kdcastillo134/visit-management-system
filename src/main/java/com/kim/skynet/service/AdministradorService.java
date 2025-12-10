package com.kim.skynet.service;

import com.kim.skynet.model.Administrador;
import com.kim.skynet.model.Rol;
import com.kim.skynet.model.Usuario;
import com.kim.skynet.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdministradorService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Administrador> listarAdministradores() {
        List<Usuario> usuarios = usuarioRepository.findByRolId(Rol.RolesEnum.ADMIN.getId());
        return usuarios.stream().map(Administrador::new).collect(Collectors.toList());
    }

    public Administrador obtener(Long id) {
        return usuarioRepository.findById(id).map(Administrador::new).orElse(null);
    }
}
