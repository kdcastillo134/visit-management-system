
package com.kim.skynet.controller;

import com.kim.skynet.model.Cliente;
import com.kim.skynet.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;
    
    @Value("${google.maps.api.key}")
    private String googleMapsApiKey;

    @GetMapping
    public String listarClientes(Model model) {
        model.addAttribute("clientes", clienteService.listarTodos());
        return "clientes/clientes";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("cliente", new Cliente());
        model.addAttribute("apiKey", googleMapsApiKey);
        return "clientes/cliente_form";
    }

    @PostMapping("/guardar")
    public String guardarCliente(@ModelAttribute("cliente") Cliente cliente, Model model) {
        try {
            clienteService.guardar(cliente);
            return "redirect:/clientes";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("cliente", cliente);
            model.addAttribute("accion", "guardar");
            model.addAttribute("apiKey", googleMapsApiKey);
            return "clientes/cliente_form";
        }
    }

   @GetMapping("/editar/{id}")
    public String editarCliente(@PathVariable Long id, Model model) {
        Cliente cliente = clienteService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        model.addAttribute("cliente", cliente);
        model.addAttribute("accion", "actualizar");
        model.addAttribute("apiKey", googleMapsApiKey);
        return "clientes/cliente_form";
    }
   
        @PostMapping("/actualizar")
    public String actualizarCliente(@ModelAttribute("cliente") Cliente cliente, Model model) {
        try {
            clienteService.actualizar(cliente.getId(), cliente);
            return "redirect:/clientes";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("cliente", cliente);
            model.addAttribute("accion", "actualizar");
            model.addAttribute("apiKey", googleMapsApiKey);
            return "clientes/cliente_form";
        }
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCliente(@PathVariable Long id) {
        clienteService.eliminar(id);
        return "redirect:/clientes";
    }
}

