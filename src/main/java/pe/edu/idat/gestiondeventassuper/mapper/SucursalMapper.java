package pe.edu.idat.gestiondeventassuper.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import pe.edu.idat.gestiondeventassuper.dto.sucursal.SucursalRequest;
import pe.edu.idat.gestiondeventassuper.dto.sucursal.SucursalResponse;
import pe.edu.idat.gestiondeventassuper.entity.Sucursal;

@Mapper(componentModel = "spring")
public interface SucursalMapper {
    SucursalResponse toResponse(Sucursal sucursal);

    Sucursal toEntity(SucursalRequest sucursalRequest);

    void updateEntityFromRequest(SucursalRequest sucursalRequest, @MappingTarget Sucursal sucursal);
}
