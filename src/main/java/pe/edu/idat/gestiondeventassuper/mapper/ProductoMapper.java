package pe.edu.idat.gestiondeventassuper.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import pe.edu.idat.gestiondeventassuper.dto.producto.ProductoRequest;
import pe.edu.idat.gestiondeventassuper.dto.producto.ProductoResponse;
import pe.edu.idat.gestiondeventassuper.entity.Producto;

@Mapper(componentModel = "spring")
public interface ProductoMapper {
    ProductoResponse toResponse(Producto producto);

    Producto toEntity(ProductoRequest productoRequest);

    void updateProductoFromRequest(ProductoRequest productoRequest, @MappingTarget Producto producto);
}
