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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.idat.gestiondeventassuper.dto.venta.VentaRequest;
import pe.edu.idat.gestiondeventassuper.dto.venta.VentaResponse;
import pe.edu.idat.gestiondeventassuper.dto.venta.VentaUpdateRequest;
import pe.edu.idat.gestiondeventassuper.service.VentaService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/v1/venta")
@RequiredArgsConstructor
public class VentaRestController {

    private final VentaService ventaService;

    @GetMapping
    public ResponseEntity<List<VentaResponse>> listarVentas(@RequestParam(required = false) Long id, @RequestParam(required = false) LocalDate fecha){
        return new ResponseEntity<>(ventaService.traerVentas(id,fecha), HttpStatus.OK);
    }

    @GetMapping("/activas")
    public ResponseEntity<List<VentaResponse>> listarVentasActivas(){
        return new ResponseEntity<>(ventaService.traerVentaActivas(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<VentaResponse> crearVenta(@Valid @RequestBody VentaRequest ventaRequest){
        return new ResponseEntity<>(ventaService.crearVenta(ventaRequest), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VentaResponse> actualizarVenta(@PathVariable Long id, @Valid @RequestBody VentaUpdateRequest ventaUpdateRequest){
        return new ResponseEntity<>(ventaService.actualizarVenta(id,ventaUpdateRequest), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarVenta(@PathVariable Long id){
        ventaService.eliminarVenta(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
