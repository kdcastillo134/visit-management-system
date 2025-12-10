
package com.kim.skynet.service;

import com.kim.skynet.model.Rol;
import com.kim.skynet.model.Supervisor;
import com.kim.skynet.model.Tecnico;
import com.kim.skynet.model.Usuario;
import com.kim.skynet.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SupervisorService {
     @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Supervisor> listarSupervisores() {
        List<Usuario> usuarios = usuarioRepository.findByRolId(Rol.RolesEnum.SUPERVISOR.getId());
        return usuarios.stream().map(Supervisor::new).collect(Collectors.toList());
    }

    public Supervisor obtener(Long id) {
        return usuarioRepository.findById(id).map(Supervisor::new).orElse(null);
    }
    
    public Supervisor obtenerPorCorreo(String correo) {
    return usuarioRepository.findByCorreo(correo).map(Supervisor::new).orElse(null);
    }
    
    public List<Tecnico> obtenerTecnicosAsignados(String correoSupervisor) {
    List<Usuario> usuarios = usuarioRepository.findBySupervisorCorreo(correoSupervisor);
    return usuarios.stream().map(Tecnico::new).collect(Collectors.toList());
    }
}
