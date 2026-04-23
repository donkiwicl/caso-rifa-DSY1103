package dev.rampmaster.rifa.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RifaDTO {
    private int id = 0;
    @NotBlank(message = "Se requiere el nombre de la rifa")
    private String name;
    @NotNull(message = "Indicar un campo")
    private String description;
}
