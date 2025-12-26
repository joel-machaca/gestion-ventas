package pe.edu.idat.gestiondeventassuper.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.idat.gestiondeventassuper.dto.producto.ProductoRequest;
import pe.edu.idat.gestiondeventassuper.dto.producto.ProductoResponse;
import pe.edu.idat.gestiondeventassuper.entity.Producto;
import pe.edu.idat.gestiondeventassuper.exception.NotFoundException;
import pe.edu.idat.gestiondeventassuper.mapper.ProductoMapper;
import pe.edu.idat.gestiondeventassuper.repository.ProductoRepository;
import pe.edu.idat.gestiondeventassuper.service.ProductoService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;

    @Override
    public List<ProductoResponse> listarProductos() {
        return productoRepository
                .findAll()
                .stream()
                .map(productoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProductoResponse crearProducto(ProductoRequest productoRequest) {
        Producto producto= productoMapper.toEntity(productoRequest);
        return productoMapper.toResponse(productoRepository.save(producto));
    }

    @Override
    public ProductoResponse actualizarProducto(Long id, ProductoRequest productoRequest) {
        Producto producto=productoRepository.findById(id)
                .orElseThrow(()->new NotFoundException("producto no encontrado"));

        productoMapper.updateProductoFromRequest(productoRequest,producto);

        return productoMapper.toResponse(productoRepository.save(producto));
    }

    @Override
    public void eliminarProducto(Long id) {
        Producto producto=productoRepository.findById(id)
                .orElseThrow(()->new NotFoundException("producto no encontrado"));
        productoRepository.delete(producto);
    }
}
