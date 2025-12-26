package pe.edu.idat.gestiondeventassuper.dto.estadisticas;

public record ProductoMasVendidoResponse(
        Long productoId,
        String nombre,
        Long cantidadVendida
) {
}
