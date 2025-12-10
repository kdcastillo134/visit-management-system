
package com.kim.skynet.controller;

import com.kim.skynet.model.Visita;
import com.kim.skynet.model.Tecnico;
import com.kim.skynet.model.Supervisor;
import com.kim.skynet.model.Usuario;
import com.kim.skynet.service.ClienteService;
import com.kim.skynet.service.TecnicoService;
import com.kim.skynet.service.SupervisorService;
import com.kim.skynet.service.UsuarioService;
import com.kim.skynet.service.VisitaService;
import java.security.Principal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/visitas")
public class VisitaController {

   @Autowired
    private VisitaService visitaService;

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private TecnicoService tecnicoService;

    @Autowired
    private SupervisorService supervisorService;
    
    @Autowired
    private UsuarioService usuarioService;
    
    @GetMapping
    public String listarVisitas(Model model, Principal principal) {
        String correo = principal.getName();
        Usuario usuario = usuarioService.obtenerPorCorreo(correo);

        if (usuario.getRol().getNombre().equalsIgnoreCase("ADMIN")) {
            model.addAttribute("visitas", visitaService.listarVisitas());
        } else if (usuario.getRol().getNombre().equalsIgnoreCase("SUPERVISOR")) {
            Supervisor supervisor = supervisorService.obtenerPorCorreo(correo);
            model.addAttribute("visitas",
                    visitaService.listarVisitasPorSupervisor(supervisor.getId()));
        }

        return "visita/visita_list";
    }
   
    
    @GetMapping("/form")
    public String mostrarFormularioVisita(Model model) {

    model.addAttribute("visita", new Visita());
    model.addAttribute("tecnicos", tecnicoService.listarTecnicos());
    model.addAttribute("supervisores", supervisorService.listarSupervisores());
    model.addAttribute("clientes", clienteService.listarTodos());

    return "visita/visita_form";
}

    @GetMapping("/nueva")
    public String nuevaVisita(Model model, Principal principal) {
        model.addAttribute("visita", new Visita());
        model.addAttribute("clientes", clienteService.listarTodos());

        String correoUsuario = principal.getName();
        Usuario usuario = usuarioService.obtenerPorCorreo(correoUsuario);

        if (usuario.getRol().getNombre().equalsIgnoreCase("SUPERVISOR")) {
            Supervisor supervisor = supervisorService.obtenerPorCorreo(correoUsuario);
            model.addAttribute("tecnicos",
                    tecnicoService.listarTecnicosPorSupervisor(supervisor.getId()));
        } else { 
            model.addAttribute("tecnicos", tecnicoService.listarTecnicos());
        }

        return "visita/visita_form";
    }

    @PostMapping("/guardar")
    public String guardarVisita(@ModelAttribute("visita") Visita visita,
                                Principal principal,
                                RedirectAttributes redirectAttrs) {
        try {
            
            String correoUsuario = principal.getName();
            Supervisor supervisor = supervisorService
                .obtenerPorCorreo(correoUsuario);
            
             if (supervisor == null) {
            redirectAttrs.addFlashAttribute("error", 
                "No se pudo identificar al supervisor que está creando la visita.");
            return "redirect:/visitas/nueva";
             }
            visita.setSupervisor(supervisor);
            
            visitaService.crearVisita(visita);
            redirectAttrs.addFlashAttribute("success", "Visita planificada correctamente.");
        } catch (RuntimeException ex) {
            redirectAttrs.addFlashAttribute("error", ex.getMessage());
            return "redirect:/visitas/nueva";
        }
        
        
        
        return "redirect:/visitas";
    }

    @GetMapping("/tecnico/{id}")
    public String visitasTecnico(@PathVariable("id") Long tecnicoId, Model model) {
        List<Visita> visitasHoy = visitaService.obtenerPorTecnicoYFecha(tecnicoId, LocalDate.now());
        model.addAttribute("visitas", visitasHoy);
        model.addAttribute("fecha", LocalDate.now());
        return "visita/visita_tecnico";
    }

    @PostMapping("/estado/{id}")
    public String cambiarEstado(@PathVariable("id") Long id,
                                @RequestParam("estado") String estado,
                                RedirectAttributes redirectAttrs) {
        visitaService.cambiarEstado(id, estado);
        redirectAttrs.addFlashAttribute("success", "Estado actualizado correctamente.");
        return "redirect:/visitas";
    }
    
    @GetMapping("/editar/{id}")
    public String editarVisita(@PathVariable Long id, Model model, Principal principal, RedirectAttributes redirectAttrs) {

        Visita visita = visitaService.obtenerPorId(id)
                .orElse(null);

        if (visita == null) {
            redirectAttrs.addFlashAttribute("error", "La visita no existe.");
            return "redirect:/visitas";
        }

        model.addAttribute("visita", visita);
        model.addAttribute("clientes", clienteService.listarTodos());
        
        String correoUsuario = principal.getName();
        Usuario usuario = usuarioService.obtenerPorCorreo(correoUsuario);
        if (usuario.getRol().getNombre().equalsIgnoreCase("SUPERVISOR")) {
            Supervisor supervisor = supervisorService.obtenerPorCorreo(correoUsuario);
            model.addAttribute("tecnicos",
                    tecnicoService.listarTecnicosPorSupervisor(supervisor.getId()));
        } else {
            model.addAttribute("tecnicos", tecnicoService.listarTecnicos());
        }

        return "visita/visita_form";
    }
    
    @PostMapping("/actualizar/{id}")
    public String actualizarVisita(@PathVariable Long id,
                                   @ModelAttribute("visita") Visita visitaActualizada,
                                   RedirectAttributes redirectAttrs) {

        try {
            visitaService.actualizarVisita(visitaActualizada);
            redirectAttrs.addFlashAttribute("success", "Visita actualizada exitosamente.");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("error", e.getMessage());
            return "redirect:/visitas/editar/" + id;
        }

        return "redirect:/visitas";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarVisita(@PathVariable Long id, RedirectAttributes redirectAttrs) {

        try {
            visitaService.eliminarVisita(id);
            redirectAttrs.addFlashAttribute("success", "Visita eliminada correctamente.");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/visitas";
    }
    
    @GetMapping("/dashboard")
    public String dashboard(Model model, Principal principal) {
    Supervisor supervisor = supervisorService.obtenerPorCorreo(principal.getName());
    List<Tecnico> tecnicos = tecnicoService.listarTecnicosPorSupervisor(supervisor.getId());

    model.addAttribute("supervisor", supervisor);
    model.addAttribute("tecnicos", tecnicos);

    return "dashboard/supervisor";
    }

}
