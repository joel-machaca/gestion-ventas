package pe.edu.idat.gestiondeventassuper.exception;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

import java.util.List;
import java.util.Map;

@Getter @Setter
public class ValidErrorResponse {
    LocalDateTime fecha;
    Integer estado;
    String error;
    List<Map<String,String>> errores;
}
