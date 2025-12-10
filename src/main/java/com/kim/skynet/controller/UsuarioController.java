
package com.kim.skynet.controller;

import com.kim.skynet.model.Rol;
import com.kim.skynet.model.Usuario;
import com.kim.skynet.service.SupervisorService;
import com.kim.skynet.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;
    
    @Autowired
    private SupervisorService supervisorService;

    @GetMapping("")
    public String listarUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioService.listarUsuarios());
        return "usuarios/usuario_list";
    }

    
    @GetMapping("/crear")
    public String crear(@RequestParam(required = false) Long rolId, Model model) {
        Usuario usuario = new Usuario();

        if (rolId != null) {
            usuario.setRol(new Rol());
            usuario.getRol().setId(rolId); 
        }

        model.addAttribute("usuario", usuario);

        if (rolId != null && rolId == 3) { 
            model.addAttribute("supervisores", supervisorService.listarSupervisores());
        }

        return "usuarios/usuario_form";
    }


    @PostMapping("/guardar")
    public String guardarUsuario(@ModelAttribute Usuario usuario) {
        usuarioService.guardar(usuario);
        return "redirect:/usuarios";
    }
}
