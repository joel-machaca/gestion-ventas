package pe.edu.idat.gestiondeventassuper.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExcepcionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidErrorResponse>handlerMethodArgumentNotValidException(MethodArgumentNotValidException ex){
        List<Map<String,String>> errores=ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err->Map.of(
                        "campo",err.getField(),
                        "mensaje",err.getDefaultMessage() !=null?err.getDefaultMessage():"mensaje no disponible"
                ))
                .toList();
        ValidErrorResponse errorResponse=new ValidErrorResponse();
        errorResponse.setFecha(LocalDateTime.now());
        errorResponse.setEstado(HttpStatus.BAD_REQUEST.value());
        errorResponse.setError("error de validacion");
        errorResponse.setErrores(errores);
        return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handlerNotFoundException(NotFoundException ex){
        ErrorResponse error=new ErrorResponse();
        error.setFecha(LocalDateTime.now());
        error.setEstado(HttpStatus.NOT_FOUND.value());
        error.setError("no encontrado");
        error.setMensaje(ex.getMessage());
        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }
}
