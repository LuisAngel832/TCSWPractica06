/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/RestController.java to edit this template
 */
package or.uv.TCSWPractica06.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Optional;
import or.uv.TCSWPractica06.Models.Cliente;
import or.uv.TCSWPractica06.Repository.ClienteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.server.ResponseStatusException;

/**
 *
 * @author luisg
 */
@RestController
@RequestMapping("/url")
public class ClienteController {
    private ClienteRepository clienteRepository;
    
    @GetMapping()
    public List<Cliente> list() {
        return clienteRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public Cliente get(@PathVariable Long id) { //duda, aqui en el tipo de objeto que retorna se pone el modelo, o un rsponseEntity
        Optional<Cliente> optionalCliente = clienteRepository.findById(id);
        
        if(optionalCliente.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente con id " + id + " no encontrado");
        }
        
        return optionalCliente.get();
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> put(@PathVariable Long id, @RequestBody Cliente cliente) {
        Optional<Cliente> optionalCliente = clienteRepository.findById(id);
        
        if(optionalCliente.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "El cliente con el id " + id + " ya esta registrado ");
        }
        
        Cliente clientExistente = optionalCliente.get();
        clientExistente.setDireccion(cliente.getDireccion());
        clientExistente.setNombre(clientExistente.getNombre());
        clientExistente.setTelefono(cliente.getTelefono());
        clientExistente.setVentas(cliente.getVentas());
        
        clienteRepository.save(clientExistente);
        return ResponseEntity.ok(clientExistente);
    }
    
    @PostMapping
    public ResponseEntity<?> post(@RequestBody Cliente cliente) {
       return null;
        
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        return null;
    }
    
}
