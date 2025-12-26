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
import pe.edu.idat.gestiondeventassuper.dto.sucursal.SucursalRequest;
import pe.edu.idat.gestiondeventassuper.dto.sucursal.SucursalResponse;
import pe.edu.idat.gestiondeventassuper.service.SucursalService;

import java.util.List;

@RestController
@RequestMapping("/v1/sucursal")
@RequiredArgsConstructor
public class SucursalRestController {
    private final SucursalService sucursalService;

    @GetMapping
    public ResponseEntity<List<SucursalResponse>> listarSucursales(){
        return new ResponseEntity<>(sucursalService.traerSucursales(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<SucursalResponse>crearSucursal(@Valid @RequestBody SucursalRequest sucursalRequest){
        return new ResponseEntity<>(sucursalService.crearSucursal(sucursalRequest),HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SucursalResponse>actualizarSucursal(@PathVariable Long id, @Valid @RequestBody SucursalRequest sucursalRequest){
        return new ResponseEntity<>(sucursalService.actualizarSucursal(id,sucursalRequest),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>eliminarSucursal(@PathVariable Long id){
        sucursalService.eliminarSucursal(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
