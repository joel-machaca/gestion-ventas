package pe.edu.idat.gestiondeventassuper.service;

import pe.edu.idat.gestiondeventassuper.dto.venta.VentaRequest;
import pe.edu.idat.gestiondeventassuper.dto.venta.VentaResponse;
import pe.edu.idat.gestiondeventassuper.dto.venta.VentaUpdateRequest;

import java.time.LocalDate;
import java.util.List;

public interface VentaService {
    List<VentaResponse>traerVentas(Long id , LocalDate fecha);
    List<VentaResponse>traerVentaActivas();
    VentaResponse crearVenta(VentaRequest ventaRequest);
    VentaResponse actualizarVenta(Long id, VentaUpdateRequest ventaUpdateRequest);
    void eliminarVenta(Long id);
}