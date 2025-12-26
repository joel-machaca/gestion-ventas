package pe.edu.idat.gestiondeventassuper.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.idat.gestiondeventassuper.dto.producto.ProductoRequest;
import pe.edu.idat.gestiondeventassuper.dto.producto.ProductoResponse;
import pe.edu.idat.gestiondeventassuper.service.ProductoService;

import java.util.List;

@RestController
@RequestMapping("/v1/producto")
@RequiredArgsConstructor
public class ProductoRestController {

    private final ProductoService productoService;

    @GetMapping
    public ResponseEntity<List<ProductoResponse>> listarProductos(){
        return new ResponseEntity<>(productoService.listarProductos(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ProductoResponse>crearProducto(@Valid @RequestBody ProductoRequest productoRequest){
        return new ResponseEntity<>(productoService.crearProducto(productoRequest),HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponse>actualizarProducto(@PathVariable Long id,@Valid @RequestBody ProductoRequest productoRequest){
        return new ResponseEntity<>(productoService.actualizarProducto(id,productoRequest),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>eliminarProducto(@PathVariable Long id){
        productoService.eliminarProducto(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
