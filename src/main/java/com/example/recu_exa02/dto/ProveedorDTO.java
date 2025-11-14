package com.example.exa02.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProveedorDTO {

    private Long id;
    private Long rucProv;
    private String razonSocial;
    private Long idTipoProv;
    private String representante;
    private Long telefono;
    private String estado;
}