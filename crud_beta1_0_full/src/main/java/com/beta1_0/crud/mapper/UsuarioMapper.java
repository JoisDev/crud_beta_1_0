package com.beta1_0.crud.mapper;

import com.beta1_0.crud.dto.UsuarioPatchDto;
import com.beta1_0.crud.dto.UsuarioRequestDto;
import com.beta1_0.crud.dto.UsuarioResponseDto;
import com.beta1_0.crud.entity.UsuarioEntity;

public class UsuarioMapper {

    public static UsuarioEntity toEntity(UsuarioRequestDto dto) {
        UsuarioEntity u = new UsuarioEntity();
        u.setNombre(dto.getNombre());
        u.setApellido(dto.getApellido());
        u.setEmail(dto.getEmail());
        u.setEstado(dto.getEstado());
        return u;
    }

    public static void updateEntityFromRequest(UsuarioEntity entity, UsuarioRequestDto dto) {
        entity.setNombre(dto.getNombre());
        entity.setApellido(dto.getApellido());
        entity.setEmail(dto.getEmail());
        entity.setEstado(dto.getEstado());
    }

    public static void patchEntityFromRequest(UsuarioEntity entity, UsuarioPatchDto dto) {
        if (dto.getNombre() != null) {
            entity.setNombre(dto.getNombre());
        }
        if (dto.getApellido() != null) {
            entity.setApellido(dto.getApellido());
        }
        if (dto.getEmail() != null) {
            entity.setEmail(dto.getEmail());
        }
        if (dto.getEstado() != null) {
            entity.setEstado(dto.getEstado());
        }
    }

    public static UsuarioResponseDto toResponseDto(UsuarioEntity entity) {
        UsuarioResponseDto dto = new UsuarioResponseDto();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setApellido(entity.getApellido());
        dto.setEmail(entity.getEmail());
        dto.setEstado(entity.getEstado());
        return dto;
    }
}
