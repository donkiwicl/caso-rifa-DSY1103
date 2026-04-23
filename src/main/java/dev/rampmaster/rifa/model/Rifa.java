package dev.rampmaster.rifa.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name="rifa")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Rifa {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id;
    @NotBlank(message = "Se requiere el nombre de la rifa")
    @Column(length = 100, nullable = false, unique = true)
    private String name;
    @NotNull(message = "Indicar un campo")
    @Column(length = 512)
    private String description;
    @Column()
    private Date createdAt;
    @NotNull(message = "Indicar si se realizo la rifa o no")
    @Column(nullable = false)
    private boolean active;
}
