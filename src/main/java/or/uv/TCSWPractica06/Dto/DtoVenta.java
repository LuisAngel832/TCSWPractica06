/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package or.uv.TCSWPractica06.Dto;

import java.util.List;
import or.uv.TCSWPractica06.Models.DetalleVenta;

/**
 *
 * @author luisg
 */
public class DtoVenta {
    
    private long idCliente;
    private List<DetalleVenta> detalles;

    public long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(long idCliente) {
        this.idCliente = idCliente;
    }

    public List<DetalleVenta> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleVenta> detalles) {
        this.detalles = detalles;
    }
    
    
    
}
