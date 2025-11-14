package com.example.exa02.dto;

import java.time.LocalDate;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteDTO {
    private Long id;
    private String nombre;
    private String apellido;
    private LocalDate fecha_Nac;
    private Long carreraId;
}
