package pe.edu.idat.gestiondeventassuper.dto.venta;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import pe.edu.idat.gestiondeventassuper.dto.detalleVenta.DetalleVentaRequest;

import java.util.List;

public record VentaRequest(
        @NotNull(message = "La sucursal es obligatoria")
        Long sucursalId,

        @NotEmpty(message = "Debe haber al menos un detalle de venta")
        List<DetalleVentaRequest> detalle
) {
}
