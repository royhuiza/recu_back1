package com.example.exa02.service.general.impl;

import com.example.exa02.controller.error.ResourceNotFoundException;
import com.example.exa02.dto.TipoProveedorDTO;
import com.example.exa02.entity.TipoProveedor;
import com.example.exa02.mapper.TipoProveedorMapper;
import com.example.exa02.repository.TipoProveedorRepository;
import com.example.exa02.service.general.service.TipoProveedorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TipoProveedorServiceImpl implements TipoProveedorService {

    private final TipoProveedorRepository tipoProveedorRepository;
    private final TipoProveedorMapper tipoProveedorMapper;

    @Override
    public TipoProveedorDTO create(TipoProveedorDTO dto) throws ServiceException {
        try {
            TipoProveedor entity = tipoProveedorMapper.toEntity(dto);
            TipoProveedor saved = tipoProveedorRepository.save(entity);
            return tipoProveedorMapper.toDTO(saved);
        } catch (Exception e) {
            log.error("Error al crear el TipoProveedor", e);
            throw new ServiceException("Error al crear el TipoProveedor", e);
        }
    }

    @Override
    public TipoProveedorDTO read(Long id) throws ServiceException {
        try {
            TipoProveedor tipo = tipoProveedorRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("TipoProveedor con id " + id + " no encontrado"));
            return tipoProveedorMapper.toDTO(tipo);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al leer el TipoProveedor con id " + id, e);
        }
    }

    @Override
    public TipoProveedorDTO update(Long id, TipoProveedorDTO dto) throws ServiceException {
        try {
            TipoProveedor tipo = tipoProveedorRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("TipoProveedor con id " + id + " no encontrado"));

            tipo.setDescripcion(dto.getDescripcion());

            TipoProveedor actualizado = tipoProveedorRepository.save(tipo);
            return tipoProveedorMapper.toDTO(actualizado);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar el TipoProveedor con id " + id, e);
        }
    }

    @Override
    public void delete(Long id) throws ServiceException {
        try {
            if (!tipoProveedorRepository.existsById(id)) {
                throw new ResourceNotFoundException("TipoProveedor con id " + id + " no encontrado");
            }
            tipoProveedorRepository.deleteById(id);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el TipoProveedor con id " + id, e);
        }
    }

    @Override
    public List<TipoProveedorDTO> listAll() throws ServiceException {
        try {
            List<TipoProveedor> tipos = tipoProveedorRepository.findAll();
            return tipoProveedorMapper.toDTOList(tipos);
        } catch (Exception e) {
            throw new ServiceException("Error al listar todos los tipos de proveedor", e);
        }
    }
}