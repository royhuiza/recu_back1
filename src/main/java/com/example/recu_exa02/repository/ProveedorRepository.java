package com.example.exa02.repository;

import com.example.exa02.entity.Estudiante;
import com.example.exa02.entity.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
    // Verificar si existe un proveedor por RUC
    boolean existsByRucProv(Long rucProv);

    // Verificar si existe un proveedor por razón social (ignorando mayúsculas/minúsculas)
    boolean existsByRazonSocialIgnoreCase(String razonSocial);
}
