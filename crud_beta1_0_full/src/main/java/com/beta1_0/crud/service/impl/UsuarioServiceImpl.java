package com.beta1_0.crud.service.impl;

import com.beta1_0.crud.dto.UsuarioPatchDto;
import com.beta1_0.crud.dto.UsuarioRequestDto;
import com.beta1_0.crud.dto.UsuarioResponseDto;
import com.beta1_0.crud.entity.UsuarioEntity;
import com.beta1_0.crud.exception.UsuarioNoEncontradoException;
import com.beta1_0.crud.mapper.UsuarioMapper;
import com.beta1_0.crud.repository.UsuarioRepository;
import com.beta1_0.crud.service.UsuarioService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository repo;

    public UsuarioServiceImpl(UsuarioRepository repo) {
        this.repo = repo;
    }

    @Override
    public UsuarioResponseDto crearUsuario(UsuarioRequestDto dto) {
        UsuarioEntity nuevo = UsuarioMapper.toEntity(dto);
        UsuarioEntity guardado = repo.save(nuevo);
        return UsuarioMapper.toResponseDto(guardado);
    }

    @Override
    public List<UsuarioResponseDto> listarUsuarios() {
        List<UsuarioEntity> lista = repo.findAll();
        List<UsuarioResponseDto> respuesta = new ArrayList<>();

        for (UsuarioEntity u : lista) {
            respuesta.add(UsuarioMapper.toResponseDto(u));
        }

        return respuesta;
    }

    @Override
    public UsuarioResponseDto obtenerUsuario(Long id) {
        UsuarioEntity entity = repo.findById(id)
                .orElseThrow(() -> new UsuarioNoEncontradoException("Usuario con id " + id + " no existe"));
        return UsuarioMapper.toResponseDto(entity);
    }

    @Override
    public UsuarioResponseDto actualizarUsuario(Long id, UsuarioRequestDto dto) {
        Optional<UsuarioEntity> optional = repo.findById(id);
        if (optional.isEmpty()) {
            throw new UsuarioNoEncontradoException("Usuario con id " + id + " no existe");
        }

        UsuarioEntity entity = optional.get();
        UsuarioMapper.updateEntityFromRequest(entity, dto);
        UsuarioEntity actualizado = repo.save(entity);

        return UsuarioMapper.toResponseDto(actualizado);
    }

    @Override
    public UsuarioResponseDto actualizarParcialUsuario(Long id, UsuarioPatchDto dto) {
        Optional<UsuarioEntity> optional = repo.findById(id);
        if (optional.isEmpty()) {
            throw new UsuarioNoEncontradoException("Usuario con id " + id + " no existe");
        }

        UsuarioEntity entity = optional.get();
        UsuarioMapper.patchEntityFromRequest(entity, dto);
        UsuarioEntity actualizado = repo.save(entity);

        return UsuarioMapper.toResponseDto(actualizado);
    }

    @Override
    public void eliminarUsuario(Long id) {
        if (!repo.existsById(id)) {
            throw new UsuarioNoEncontradoException("Usuario con id " + id + " no existe");
        }
        repo.deleteById(id);
    }
}
