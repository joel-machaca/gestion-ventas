package pe.edu.idat.gestiondeventassuper.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.idat.gestiondeventassuper.entity.Venta;
import pe.edu.idat.gestiondeventassuper.enums.EstadoVenta;

import java.time.LocalDate;
import java.util.List;

public interface VentaRepository extends JpaRepository<Venta,Long> {
    List<Venta> findByEstado (EstadoVenta estado);
    List<Venta> findByFecha(LocalDate fecha);
    List<Venta> findBySucursalId(Long id);
    List<Venta> findBySucursalIdAndFecha(Long sucursalId, LocalDate fecha);
}
