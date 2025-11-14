package com.example.exa02.mapper;

import com.example.exa02.dto.TipoProveedorDTO;
import com.example.exa02.entity.TipoProveedor;
import com.example.exa02.mapper.base.BaseMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TipoProveedorMapper extends BaseMapper<TipoProveedor, TipoProveedorDTO> {

}
