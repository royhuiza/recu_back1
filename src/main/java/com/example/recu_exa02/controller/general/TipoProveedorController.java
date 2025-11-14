package com.example.exa02.controller.general;

import com.example.exa02.dto.TipoProveedorDTO;
import com.example.exa02.service.general.service.TipoProveedorService;
import lombok.RequiredArgsConstructor;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/tipos-proveedor")
@CrossOrigin(origins = "http://localhost:4200")
public class TipoProveedorController {

    private final TipoProveedorService tipoProveedorService;

    @GetMapping
    public ResponseEntity<List<TipoProveedorDTO>> listAll() throws ServiceException {
        return ResponseEntity.ok(tipoProveedorService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoProveedorDTO> read(@PathVariable Long id) throws ServiceException {
        TipoProveedorDTO dto = tipoProveedorService.read(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<TipoProveedorDTO> create(@RequestBody TipoProveedorDTO tipoProveedorDTO) throws ServiceException {
        TipoProveedorDTO created = tipoProveedorService.create(tipoProveedorDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoProveedorDTO> update(@PathVariable Long id,
                                                   @RequestBody TipoProveedorDTO tipoProveedorDTO) throws ServiceException {
        TipoProveedorDTO updated = tipoProveedorService.update(id, tipoProveedorDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        tipoProveedorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
