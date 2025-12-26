package pe.edu.idat.gestiondeventassuper.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.edu.idat.gestiondeventassuper.dto.venta.VentaResponse;
import pe.edu.idat.gestiondeventassuper.entity.Venta;

@Mapper(componentModel = "spring",uses = DetalleVentaMapper.class)
public interface VentaMapper {

    @Mapping(source = "sucursal.nombre",target = "sucursalNombre")
    VentaResponse toResponse (Venta venta);

}
