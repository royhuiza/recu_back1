package com.example.exa02.service.general.impl;

import com.example.exa02.controller.error.ResourceNotFoundException;
import com.example.exa02.dto.ProveedorDTO;
import com.example.exa02.entity.Proveedor;
import com.example.exa02.entity.TipoProveedor;
import com.example.exa02.mapper.ProveedorMapper;
import com.example.exa02.repository.ProveedorRepository;
import com.example.exa02.repository.TipoProveedorRepository;
import com.example.exa02.service.general.service.ProveedorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository proveedorRepository;
    private final ProveedorMapper proveedorMapper;
    private final TipoProveedorRepository tipoProveedorRepository;

    @Override
    public ProveedorDTO create(ProveedorDTO proveedorDTO) throws ServiceException {
        try {
            TipoProveedor tipoProveedor = null;

            if (proveedorDTO.getIdTipoProv() != null) {
                tipoProveedor = tipoProveedorRepository.findById(proveedorDTO.getIdTipoProv())
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "TipoProveedor con id " + proveedorDTO.getIdTipoProv() + " no encontrado"));
            }

            Proveedor proveedor = proveedorMapper.toEntity(proveedorDTO);
            proveedor.setTipoProveedor(tipoProveedor);

            Proveedor newProv = proveedorRepository.save(proveedor);
            return proveedorMapper.toDTO(newProv);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error al crear el Proveedor", e);
            throw new ServiceException("Error al crear el Proveedor", e);
        }
    }

    @Override
    public ProveedorDTO read(Long id) throws ServiceException {
        try {
            Proveedor proveedor = proveedorRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Proveedor con id " + id + " no encontrado"));
            return proveedorMapper.toDTO(proveedor);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al leer el proveedor con id " + id, e);
        }
    }

    @Override
    public ProveedorDTO update(Long id, ProveedorDTO proveedorDTO) throws ServiceException {
        try {
            Proveedor proveedor = proveedorRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Proveedor con id " + id + " no encontrado"));

            proveedor.setRucProv(proveedorDTO.getRucProv());
            proveedor.setRazonSocial(proveedorDTO.getRazonSocial());
            proveedor.setRepresentante(proveedorDTO.getRepresentante());
            proveedor.setTelefono(proveedorDTO.getTelefono());
            proveedor.setEstado(proveedorDTO.getEstado());

            if (proveedorDTO.getIdTipoProv() != null) {
                TipoProveedor tipoProveedor = tipoProveedorRepository.findById(proveedorDTO.getIdTipoProv())
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "TipoProveedor con id " + proveedorDTO.getIdTipoProv() + " no encontrado"));
                proveedor.setTipoProveedor(tipoProveedor);
            }

            Proveedor actualizado = proveedorRepository.save(proveedor);
            return proveedorMapper.toDTO(actualizado);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar el proveedor con id " + id, e);
        }
    }

    @Override
    public void delete(Long id) throws ServiceException {
        try {
            if (!proveedorRepository.existsById(id)) {
                throw new ResourceNotFoundException("Proveedor con id " + id + " no encontrado");
            }
            proveedorRepository.deleteById(id);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el proveedor con id " + id, e);
        }
    }

    @Override
    public List<ProveedorDTO> listAll() throws ServiceException {
        try {
            List<Proveedor> proveedores = proveedorRepository.findAll();
            return proveedorMapper.toDTOList(proveedores);
        } catch (Exception e) {
            throw new ServiceException("Error al listar todos los proveedores", e);
        }
    }
}