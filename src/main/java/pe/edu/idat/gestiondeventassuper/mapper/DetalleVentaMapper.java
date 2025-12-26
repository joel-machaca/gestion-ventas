package pe.edu.idat.gestiondeventassuper.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import pe.edu.idat.gestiondeventassuper.dto.detalleVenta.DetalleVentaResponse;
import pe.edu.idat.gestiondeventassuper.entity.DetalleVenta;

@Mapper(componentModel = "spring")
public interface DetalleVentaMapper {
    @Mapping(source = "producto.nombre", target = "productoNombre")
    @Mapping(source = "producto.precio", target = "precio")
    @Mapping(expression = "java(detalleVenta.getCantidadProd()*detalleVenta.getPrecio())" ,target = "subtotal")
    DetalleVentaResponse toResponse(DetalleVenta detalleVenta);

}
