/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/Repository.java to edit this template
 */
package or.uv.TCSWPractica06.Repository;

import or.uv.TCSWPractica06.Models.DetalleVenta;
import org.springframework.data.repository.CrudRepository;

/**
 *
 * @author luisg
 */
public interface DetalleVentaRepository extends CrudRepository<DetalleVenta, Long> {
    
}
