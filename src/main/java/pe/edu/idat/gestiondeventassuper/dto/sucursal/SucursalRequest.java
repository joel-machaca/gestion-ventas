package pe.edu.idat.gestiondeventassuper.dto.sucursal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SucursalRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2,max = 50,message = "el nombre debe tener entre 2 y 50 caracteres")
        String nombre,

        @NotBlank(message = "La descripcion es obligatoria")
        @Size(min = 2,max = 100,message = "el nombre debe tener entre 2 y 100 caracteres")
        String direccion
) {
}
