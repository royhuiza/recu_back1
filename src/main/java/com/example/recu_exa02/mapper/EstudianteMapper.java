package com.example.exa02.mapper;

import com.example.exa02.dto.EstudianteDTO;
import com.example.exa02.entity.Estudiante;
import com.example.exa02.mapper.base.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
@Mapper(componentModel = "spring")
public interface EstudianteMapper extends BaseMapper<Estudiante, EstudianteDTO> {
    /*//DTO a Entitu
    @Mapping(target = "carrera", ignore = true)
    Estudiante toEntity(EstudianteDTO dto);

    //Entity a DTO
    @Mapping(source = "carrera.id", target = "carreraId")
    @Mapping(source = "carrera.nombre", target = "carreraNombre")
    EstudianteDTO toDTO(Estudiante entity);*/
}
