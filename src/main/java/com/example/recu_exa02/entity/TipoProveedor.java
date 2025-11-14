package com.example.exa02.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "TIPO_PROVEEDOR")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipoProveedor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_TIPO_PROV")
    private Long idTipoProv;

    @Column(name = "DESCRIPCION", nullable = false, length = 300)
    private String descripcion;
}

