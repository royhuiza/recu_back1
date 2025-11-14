package com.example.exa02.controller.general;
import com.example.exa02.dto.EstudianteDTO;
import com.example.exa02.dto.ProductoDTO;
import com.example.exa02.service.general.service.EstudianteService;
import com.example.exa02.service.general.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/estudiantes")
@CrossOrigin(origins = "http://localhost:4200")
public class EstudianteController {

    private final EstudianteService estudianteService;

    @GetMapping
    public ResponseEntity<List<EstudianteDTO>> listAll() throws ServiceException {
        return ResponseEntity.ok(estudianteService.listAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<EstudianteDTO> read(@PathVariable Long id) throws ServiceException {
        EstudianteDTO dto = estudianteService.read(id);
        return ResponseEntity.ok(dto);
    }
    @PostMapping
    public ResponseEntity<EstudianteDTO> create(@RequestBody EstudianteDTO estudianteDTO) throws ServiceException {
        EstudianteDTO created = estudianteService.create(estudianteDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<EstudianteDTO> update(@PathVariable Long id, @RequestBody EstudianteDTO estudianteDTO) throws ServiceException {
        EstudianteDTO updated = estudianteService.update(id, estudianteDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        estudianteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
