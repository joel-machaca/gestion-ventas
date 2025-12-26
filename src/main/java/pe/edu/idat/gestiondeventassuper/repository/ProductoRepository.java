package pe.edu.idat.gestiondeventassuper.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pe.edu.idat.gestiondeventassuper.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto,Long> {
}
