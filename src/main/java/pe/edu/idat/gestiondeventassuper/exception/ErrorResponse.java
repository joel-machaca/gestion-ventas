package pe.edu.idat.gestiondeventassuper.exception;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter @Setter
public class ErrorResponse {
    LocalDateTime fecha;
    Integer estado;
    String error;
    String mensaje;
}
