package com.beta1_0.crud.controller;

import com.beta1_0.crud.dto.UsuarioPatchDto;
import com.beta1_0.crud.dto.UsuarioRequestDto;
import com.beta1_0.crud.dto.UsuarioResponseDto;
import com.beta1_0.crud.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    // GET /usuarios
    @GetMapping
    public ResponseEntity<List<UsuarioResponseDto>> listar() {
        List<UsuarioResponseDto> lista = service.listarUsuarios();
        return ResponseEntity.ok(lista);
    }

    // GET /usuarios/{id}
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDto> obtener(@PathVariable Long id) {
        UsuarioResponseDto dto = service.obtenerUsuario(id);
        return ResponseEntity.ok(dto);
    }

    // POST /usuarios
    @PostMapping
    public ResponseEntity<UsuarioResponseDto> crear(@Valid @RequestBody UsuarioRequestDto dto) {
        UsuarioResponseDto creado = service.crearUsuario(dto);
        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }

    // PUT /usuarios/{id}
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDto> actualizar(@PathVariable Long id,
                                                         @Valid @RequestBody UsuarioRequestDto dto) {
        UsuarioResponseDto actualizado = service.actualizarUsuario(id, dto);
        return ResponseEntity.ok(actualizado);
    }

    // PATCH /usuarios/{id}
    @PatchMapping("/{id}")
    public ResponseEntity<UsuarioResponseDto> actualizarParcial(@PathVariable Long id,
                                                                @RequestBody UsuarioPatchDto dto) {
        UsuarioResponseDto actualizado = service.actualizarParcialUsuario(id, dto);
        return ResponseEntity.ok(actualizado);
    }

    // DELETE /usuarios/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminarUsuario(id);
        return ResponseEntity.noContent().build();
    }
}
