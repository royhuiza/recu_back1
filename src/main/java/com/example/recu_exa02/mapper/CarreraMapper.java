package com.example.exa02.mapper;

import com.example.exa02.dto.CarreraDTO;
import com.example.exa02.entity.Carrera;
import com.example.exa02.mapper.base.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
@Mapper(componentModel = "spring")
public interface CarreraMapper extends BaseMapper<Carrera, CarreraDTO> {

}
