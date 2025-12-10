
package com.kim.skynet.service;

import com.kim.skynet.model.Cliente;
import com.kim.skynet.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    public Cliente guardar(Cliente cliente) throws Exception {
        if (clienteRepository.existsByCorreo(cliente.getCorreo())) {
            throw new Exception("El correo ya está registrado.");
        }
        return clienteRepository.save(cliente);
    }

    public Cliente actualizar(Long id, Cliente clienteActualizado) throws Exception {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new Exception("Cliente no encontrado."));
        
        //valida si el correo ya esta registrado para evitar tener 2 clientes con el mismo
        if (!cliente.getCorreo().equals(clienteActualizado.getCorreo()) &&
            clienteRepository.existsByCorreo(clienteActualizado.getCorreo())) {
            throw new Exception("El correo ya está registrado en otro cliente.");
        }

        cliente.setNombre(clienteActualizado.getNombre());
        cliente.setDireccion(clienteActualizado.getDireccion());
        cliente.setTelefono(clienteActualizado.getTelefono());
        cliente.setCorreo(clienteActualizado.getCorreo());
        cliente.setLatitud(clienteActualizado.getLatitud());
        cliente.setLongitud(clienteActualizado.getLongitud());

        return clienteRepository.save(cliente);
    }

    public void eliminar(Long id) {
        clienteRepository.deleteById(id);
    }
}
