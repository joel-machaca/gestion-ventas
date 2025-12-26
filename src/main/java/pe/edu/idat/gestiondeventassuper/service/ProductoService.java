package pe.edu.idat.gestiondeventassuper.service;

import pe.edu.idat.gestiondeventassuper.dto.producto.ProductoRequest;
import pe.edu.idat.gestiondeventassuper.dto.producto.ProductoResponse;

import java.util.List;

public interface ProductoService {
    List<ProductoResponse>listarProductos();
    ProductoResponse crearProducto(ProductoRequest productoRequest);
    ProductoResponse actualizarProducto(Long id, ProductoRequest productoRequest);
    void eliminarProducto(Long id);
}
