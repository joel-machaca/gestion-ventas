package pe.edu.idat.gestiondeventassuper.dto.venta;

import pe.edu.idat.gestiondeventassuper.dto.detalleVenta.DetalleVentaResponse;
import pe.edu.idat.gestiondeventassuper.enums.EstadoVenta;

import java.time.LocalDate;

import java.util.List;

public record VentaResponse(
        Long id,
        LocalDate fecha,
        EstadoVenta estado,
        String sucursalNombre,
        List<DetalleVentaResponse> detalle,
        Double total

) {
}
