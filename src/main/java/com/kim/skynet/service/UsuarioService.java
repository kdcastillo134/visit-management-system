
package com.kim.skynet.service;


import com.kim.skynet.model.Rol;
import com.kim.skynet.model.Usuario;
import com.kim.skynet.repository.RolRepository;
import com.kim.skynet.repository.UsuarioRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public boolean existePorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo).isPresent();
    }
    
        public Usuario obtenerPorCorreo(String correo) {
        Optional<Usuario> usuario = usuarioRepository.findByCorreo(correo);
        if (usuario.isEmpty()) {
            throw new RuntimeException("Usuario no encontrado");
        }
        return usuario.get();
    }
        
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public Usuario guardar(Usuario u) {
            if (u.getPassword() != null && !u.getPassword().startsWith("$2a$")) {
                u.setPassword(passwordEncoder.encode(u.getPassword()));
            }
        return usuarioRepository.save(u);
    }
    
    public Rol obtenerRol(Rol.RolesEnum rolEnum) {
        return rolRepository.findById(rolEnum.getId())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado: " + rolEnum.name()));
    }
    public Rol obtenerRolPorNombre(String nombre) {
        return rolRepository.findByNombre(nombre)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado en la DB: " + nombre));
    }
        
}
