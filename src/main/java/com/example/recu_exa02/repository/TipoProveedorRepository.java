package com.example.exa02.repository;


import com.example.exa02.entity.Carrera;
import com.example.exa02.entity.TipoProveedor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoProveedorRepository extends JpaRepository<TipoProveedor, Long> {
    // Verificar si ya existe un tipo de proveedor con esa descripción
    boolean existsByDescripcionIgnoreCase(String descripcion);
}
