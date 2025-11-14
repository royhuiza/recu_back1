package com.example.exa02.mapper;

import com.example.exa02.dto.ProveedorDTO;
import com.example.exa02.entity.Proveedor;
import com.example.exa02.mapper.base.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProveedorMapper extends BaseMapper<Proveedor, ProveedorDTO> {

    @Override
    @Mapping(source = "tipoProveedor.idTipoProv", target = "idTipoProv") // ← aquí el cambio
    ProveedorDTO toDTO(Proveedor proveedor);

    @Override
    @Mapping(target = "tipoProveedor", ignore = true)
    Proveedor toEntity(ProveedorDTO dto);

    List<ProveedorDTO> toDTOList(List<Proveedor> proveedores);
}
