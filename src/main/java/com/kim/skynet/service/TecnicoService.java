/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kim.skynet.service;

import com.kim.skynet.model.Rol;
import com.kim.skynet.model.Tecnico;
import com.kim.skynet.model.Usuario;
import com.kim.skynet.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TecnicoService {
      @Autowired
    private UsuarioRepository usuarioRepository;


    public List<Tecnico> listarTecnicos() {
        List<Usuario> usuarios = usuarioRepository.findByRolId(Rol.RolesEnum.TECNICO.getId());
        return usuarios.stream().map(Tecnico::new).collect(Collectors.toList());
    }

    public Tecnico obtener(Long id) {
        return usuarioRepository.findById(id).map(Tecnico::new).orElse(null);
    } 
    
    public List<Tecnico> listarTecnicosPorSupervisor(Long supervisorId) {
    List<Usuario> usuarios = usuarioRepository.findBySupervisorId(supervisorId);
    return usuarios.stream().map(Tecnico::new).collect(Collectors.toList());
    }
}
