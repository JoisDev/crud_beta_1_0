package com.beta1_0.crud.service;

import com.beta1_0.crud.dto.UsuarioPatchDto;
import com.beta1_0.crud.dto.UsuarioRequestDto;
import com.beta1_0.crud.dto.UsuarioResponseDto;

import java.util.List;

public interface UsuarioService {

    UsuarioResponseDto crearUsuario(UsuarioRequestDto dto);

    List<UsuarioResponseDto> listarUsuarios();

    UsuarioResponseDto obtenerUsuario(Long id);

    UsuarioResponseDto actualizarUsuario(Long id, UsuarioRequestDto dto);

    UsuarioResponseDto actualizarParcialUsuario(Long id, UsuarioPatchDto dto);

    void eliminarUsuario(Long id);
}
