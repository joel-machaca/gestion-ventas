package pe.edu.idat.gestiondeventassuper.dto.producto;

public record ProductoResponse(
        Long id,
        String nombre,
        String categoria,
        Double precio,
        Integer cantidad
) {
}
