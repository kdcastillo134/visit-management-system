
package com.kim.skynet.repository;

import com.kim.skynet.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByCorreo(String correo);
    List<Usuario> findByRolNombre(String nombreRol);
    List<Usuario> findByRolId(Long rolId);
    List<Usuario> findBySupervisorId(Long supervisorId);
    List<Usuario> findBySupervisorCorreo(String correo);
    
}