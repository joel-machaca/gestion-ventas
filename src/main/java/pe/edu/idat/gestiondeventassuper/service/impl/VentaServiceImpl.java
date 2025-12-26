package pe.edu.idat.gestiondeventassuper.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.idat.gestiondeventassuper.dto.detalleVenta.DetalleVentaRequest;
import pe.edu.idat.gestiondeventassuper.dto.venta.VentaRequest;
import pe.edu.idat.gestiondeventassuper.dto.venta.VentaResponse;
import pe.edu.idat.gestiondeventassuper.dto.venta.VentaUpdateRequest;
import pe.edu.idat.gestiondeventassuper.entity.DetalleVenta;
import pe.edu.idat.gestiondeventassuper.entity.Producto;
import pe.edu.idat.gestiondeventassuper.entity.Sucursal;
import pe.edu.idat.gestiondeventassuper.entity.Venta;
import pe.edu.idat.gestiondeventassuper.enums.EstadoVenta;
import pe.edu.idat.gestiondeventassuper.exception.NotFoundException;
import pe.edu.idat.gestiondeventassuper.mapper.VentaMapper;
import pe.edu.idat.gestiondeventassuper.repository.ProductoRepository;
import pe.edu.idat.gestiondeventassuper.repository.SucursalRepository;
import pe.edu.idat.gestiondeventassuper.repository.VentaRepository;
import pe.edu.idat.gestiondeventassuper.service.VentaService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;
    private final SucursalRepository sucursalRepository;
    private final VentaMapper ventaMapper;


    @Override
    public List<VentaResponse> traerVentas(Long sucursalId , LocalDate fecha) {
        List<Venta> ventas;
        if (sucursalId !=null && fecha != null){
            ventas=ventaRepository.findBySucursalIdAndFecha(sucursalId,fecha);
        }else if(sucursalId != null){
            ventas=ventaRepository.findBySucursalId(sucursalId);
        }else if(fecha != null){
            ventas=ventaRepository.findByFecha(fecha);
        }else {
            ventas=ventaRepository.findAll();
        }
        return ventas.
                stream()
                .map(ventaMapper::toResponse)
                .collect(Collectors.toList());
    }

    //opcional
    @Override
    public List<VentaResponse> traerVentaActivas() {
        return ventaRepository
                .findByEstado(EstadoVenta.ACTIVA)
                .stream()
                .map(ventaMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VentaResponse crearVenta(VentaRequest ventaRequest) {
        Sucursal sucursal=sucursalRepository.findById(ventaRequest.sucursalId())
                .orElseThrow(()-> new NotFoundException("sucursal no encontrada: "+ventaRequest.sucursalId()));

        Venta newVenta=new Venta();
        newVenta.setFecha(LocalDate.now());
        newVenta.setEstado(EstadoVenta.ACTIVA);
        newVenta.setSucursal(sucursal);

        List<DetalleVenta> detallesVenta = new ArrayList<>();
        double total=0.0;

        for(DetalleVentaRequest detalle: ventaRequest.detalle()){
            Producto producto= productoRepository.findById(detalle.productoId())
                    .orElseThrow(()->new NotFoundException("Producto no encontrado: "+ detalle.productoId()));
            DetalleVenta detalleVenta=new DetalleVenta();
            detalleVenta.setVenta(newVenta);
            detalleVenta.setProducto(producto);
            detalleVenta.setCantidadProd(detalle.cantidad());
            detalleVenta.setPrecio(producto.getPrecio());

            total += detalleVenta.getPrecio()*detalleVenta.getCantidadProd();
            detallesVenta.add(detalleVenta);
        }


        newVenta.setDetalle(detallesVenta);
        newVenta.setTotal(total);

        return ventaMapper.toResponse(ventaRepository.save(newVenta));
    }

    @Override
    public VentaResponse actualizarVenta(Long id, VentaUpdateRequest ventaUpdateRequest) {
        Venta venta =ventaRepository.findById(id)
                .orElseThrow(()->new NotFoundException("venta no encontrada: "+id));

        Sucursal sucursal =sucursalRepository.findById(ventaUpdateRequest.SucursalId())
                .orElseThrow(()->new NotFoundException("sucursal no encontrada: "+id));

        venta.setSucursal(sucursal);
        return ventaMapper.toResponse(ventaRepository.save(venta));
    }

    @Override
    public void eliminarVenta(Long id) {
        Venta venta =ventaRepository.findById(id)
                .orElseThrow(()->new NotFoundException("venta no encontrada: "+id));

        venta.setEstado(EstadoVenta.ANULADA);
        ventaRepository.save(venta);
    }
}
