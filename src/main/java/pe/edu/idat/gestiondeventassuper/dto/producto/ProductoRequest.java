package pe.edu.idat.gestiondeventassuper.dto.producto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProductoRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2,max = 50,message = "el nombre debe tener entre 2 y 50 caracteres")
        String nombre,

        @NotBlank(message = "La categoria es obligatoria")
        @Size(min=2,max = 50,message = "La categoria debe tener entre 2 y 50 caracteres")
        String categoria,

        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "0.0", inclusive = true, message = "El precio no puede ser negativo")
        Double precio,

        @NotNull(message = "La cantidad es obligatoria")
        @Min(value = 0 ,message = "La cantidad no puede ser negativa")
        Integer cantidad
) {
}
