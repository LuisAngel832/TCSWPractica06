/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/Repository.java to edit this template
 */
package or.uv.TCSWPractica06.Repository;

import or.uv.TCSWPractica06.Models.Venta;
import org.springframework.data.jpa.repository.JpaRepository;


/**
 *
 * @author luisg
 */
public interface VentaRepository extends JpaRepository<Venta, Long> {
    
}
