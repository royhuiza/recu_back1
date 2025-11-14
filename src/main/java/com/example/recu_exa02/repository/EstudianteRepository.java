package com.example.exa02.repository;

import com.example.exa02.entity.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    boolean existsByNombreIgnoreCase(String nombre);
}
