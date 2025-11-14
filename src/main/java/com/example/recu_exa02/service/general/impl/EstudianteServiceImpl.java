package com.example.exa02.service.general.impl;

import com.example.exa02.controller.error.ResourceNotFoundException;
import com.example.exa02.dto.EstudianteDTO;
import com.example.exa02.dto.ProductoDTO;
import com.example.exa02.entity.Carrera;
import com.example.exa02.entity.Categoria;
import com.example.exa02.entity.Estudiante;
import com.example.exa02.entity.Producto;
import com.example.exa02.mapper.CarreraMapper;
import com.example.exa02.mapper.CategoriaMapper;
import com.example.exa02.mapper.EstudianteMapper;
import com.example.exa02.mapper.ProductoMapper;
import com.example.exa02.repository.CarreraRepository;
import com.example.exa02.repository.EstudianteRepository;
import com.example.exa02.service.general.service.EstudianteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Slf4j
@Service
@RequiredArgsConstructor
public class EstudianteServiceImpl implements EstudianteService {
    private final EstudianteRepository estudianteRepository;
    private final EstudianteMapper estudianteMapper;
    private final CarreraRepository carreraRepository;

    @Override
    public EstudianteDTO create(EstudianteDTO estudianteDTO) throws ServiceException {
        try {
            Carrera carrera = carreraRepository.getById(estudianteDTO.getCarreraId());

            Estudiante est = estudianteMapper.toEntity(estudianteDTO);
            est.setCarreraId(carrera.getId());
            Estudiante newEst = estudianteRepository.save(est);
            newEst.setCarreraId(carrera.getId());
            return estudianteMapper.toDTO(newEst);
        } catch (Exception e) {
            log.error("Error al crear el Estudiante", e);
            throw new ServiceException("Error al crear el Estudiante", e);
        }
    }

    @Override
    public EstudianteDTO read(Long aLong) throws ServiceException {
        try {
            Estudiante est = estudianteRepository.findById(aLong)
                    .orElseThrow(() -> new ResourceNotFoundException("Estudiante con id " + aLong + " no encontrada"));
            return estudianteMapper.toDTO(est);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al leer el estudiante con id " + aLong, e);
        }
    }

    @Override
    public EstudianteDTO update(Long id, EstudianteDTO estudianteDTO) throws ServiceException  {
        try {
            Estudiante estudiante = estudianteRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Estudiante con id " + id + " no encontrado"));

            estudiante.setNombre(estudianteDTO.getNombre());
            estudiante.setApellido(estudianteDTO.getApellido());
            estudiante.setFecha_Nac(estudianteDTO.getFecha_Nac());

            // Actualizamos la carrera si viene en el DTO
            if (estudianteDTO.getCarreraId() != null) {
                Carrera carrera = carreraRepository.findById(estudianteDTO.getCarreraId())
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Carrera con id " + estudianteDTO.getCarreraId() + " no encontrada"));
                estudiante.setCarreraId(carrera.getId());
            }

            Estudiante actualizado = estudianteRepository.save(estudiante);
            return estudianteMapper.toDTO(actualizado);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar el estudiante con id " + id, e);
        }
    }

    @Override
    public void delete(Long aLong) throws ServiceException {
        try {
            if (!estudianteRepository.existsById(aLong)) {
                throw new ResourceNotFoundException("Estudiante con id " + aLong + " no encontrada");
            }
            estudianteRepository.deleteById(aLong);

        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el estudiante con id " + aLong, e);
        }
    }

    @Override
    public List<EstudianteDTO> listAll() throws ServiceException {
        try {
            List<Estudiante> estudiantes = estudianteRepository.findAll();
            return estudianteMapper.toDTOList(estudiantes);
        } catch (Exception e) {
            throw new ServiceException("Error al listar todos los estudiantes", e);
        }
    }
}
