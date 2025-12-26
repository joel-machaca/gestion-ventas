package pe.edu.idat.gestiondeventassuper.dto.detalleVenta;

public record DetalleVentaResponse(
        Long id,
        String productoNombre,
        String precio,
        Integer cantidadProd,
        Double subtotal
) {
}
