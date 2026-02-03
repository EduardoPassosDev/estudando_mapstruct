package com.javeiro.usuario.business.mapstruct;

import com.javeiro.usuario.business.DTO.UsuarioRequestDTO;
import com.javeiro.usuario.business.DTO.UsuarioResponseDTO;
import com.javeiro.usuario.infrastructure.entity.UsuarioEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel =  "spring")
public interface UsuarioMapper {

    @Mapping(target = "id", ignore = true)
    UsuarioEntity paraUsuarioEntity(UsuarioRequestDTO dto);

    UsuarioResponseDTO paraResponseDTO(UsuarioEntity entity);

    List<UsuarioResponseDTO> paraListaUsuarioResponseDTO(List<UsuarioEntity> Lista);
}
