/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/RestController.java to edit this template
 */
package or.uv.TCSWPractica06.Controller;

import java.time.LocalDateTime;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Optional;
import or.uv.TCSWPractica06.Dto.DtoVenta;
import or.uv.TCSWPractica06.Models.Cliente;
import or.uv.TCSWPractica06.Models.DetalleVenta;
import or.uv.TCSWPractica06.Models.Venta;
import or.uv.TCSWPractica06.Repository.VentaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import or.uv.TCSWPractica06.Repository.ClienteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/**
 *
 * @author luisg
 */
@RestController
@RequestMapping("/venta")
public class VentaController {
    private VentaRepository ventaRepository;
    private ClienteRepository clienteRepository;
    
    @GetMapping()
    public List<Venta> list() {
        return ventaRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public Object get(@PathVariable Long id) {
        Optional<Venta> optionalVenta = ventaRepository.findById(id);
        if(optionalVenta.isPresent()){
            return optionalVenta.get();
        }else{
            return null;
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> put(@PathVariable Long id, @RequestBody DtoVenta dto) {
        Optional<Venta> optionalVenta = ventaRepository.findById(id);
        
        if(optionalVenta.isPresent()){
            Venta existente = optionalVenta.get();
            List<DetalleVenta> listDetalles = dto.getDetalles();
            
            existente.setDetalles(listDetalles);
            existente.setFecha(LocalDateTime.now());
                       
            ventaRepository.save(existente);
            return ResponseEntity.ok(existente);
        }else{
            throw new RuntimeException("Venta con el id: " + dto.getIdCliente() + "no encontrado");
        }
    }
    
    @PostMapping
    public ResponseEntity<?> post(@RequestBody DtoVenta dto) {
        Optional<Cliente> optionalCliente = clienteRepository.findById(dto.getIdCliente());
        
        if(optionalCliente.isPresent()){
            Venta venta = new Venta();
            venta.setCliente(optionalCliente.get());
            venta.setDetalles(dto.getDetalles());
            venta.setFecha(LocalDateTime.now());
            double total = 0;
            for(DetalleVenta detalle : dto.getDetalles()){
                total += detalle.getPrecio()*detalle.getCantidad();
            }
            venta.setMontoTotal(total);
            Venta newVenta = ventaRepository.save(venta);
            return ResponseEntity.ok(newVenta);
        }else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente con id " + dto.getIdCliente() + " no encontrado");

        }
        
        
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Optional<Venta> optionalVenta = ventaRepository.findById(id);

        if (optionalVenta.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Venta con id " + id + " no encontrada");
        }

        ventaRepository.delete(optionalVenta.get());
        return ResponseEntity.noContent().build();
    }

    
}
