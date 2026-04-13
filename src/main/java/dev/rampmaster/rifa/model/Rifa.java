package dev.rampmaster.rifa.model;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Rifa {
    @NotNull(message = "Se requiere un identificador valido")
    private int id;
    @NotBlank(message = "Se requiere el nombre de la rifa")
    private String name;
    @NotNull(message = "Indicar un campo")
    private String description;
    private Date createdAt;
    @NotNull(message = "Indicar si se realizo la rifa o no")
    private boolean active;
}
