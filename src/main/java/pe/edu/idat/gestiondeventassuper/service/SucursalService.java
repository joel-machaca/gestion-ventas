package pe.edu.idat.gestiondeventassuper.service;

import pe.edu.idat.gestiondeventassuper.dto.sucursal.SucursalRequest;
import pe.edu.idat.gestiondeventassuper.dto.sucursal.SucursalResponse;

import java.util.List;

public interface SucursalService {
    List<SucursalResponse> traerSucursales();
    SucursalResponse crearSucursal(SucursalRequest sucursalRequest);
    SucursalResponse actualizarSucursal(Long id,SucursalRequest sucursalRequest);
    void eliminarSucursal(Long id);
}
