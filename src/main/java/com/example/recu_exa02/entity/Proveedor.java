package com.example.exa02.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "PROVEEDORES")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Proveedor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PROV")
    private Long id;

    @Column(name = "RUC_PROV", nullable = false, unique = true, length = 11)
    private Long rucProv;

    @Column(name = "RAZON_SOCIAL", nullable = false, length = 50)
    private String razonSocial;

    @ManyToOne
    @JoinColumn(name = "ID_TIPO_PROV", referencedColumnName = "ID_TIPO_PROV")
    private TipoProveedor tipoProveedor;

    @Column(name = "REPRESENTANTE", nullable = false, length = 50)
    private String representante;

    @Column(name = "TELEFONO", nullable = false, length = 9)
    private Long telefono;

    @Column(name = "ESTADO", nullable = false, columnDefinition = "CHAR(1)")
    private String estado;

}
