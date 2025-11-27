/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/Repository.java to edit this template
 */
package or.uv.TCSWPractica06.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import or.uv.TCSWPractica06.Models.Cliente;

/**
 *
 * @author luisg
 */
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
}
