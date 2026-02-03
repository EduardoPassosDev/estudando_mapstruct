package com.javeiro.usuario.controller;


import com.javeiro.usuario.business.DTO.UsuarioRequestDTO;
import com.javeiro.usuario.business.DTO.UsuarioResponseDTO;
import com.javeiro.usuario.business.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService service;

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> salvarUsuario(@RequestBody UsuarioRequestDTO dto){
        return ResponseEntity.ok(service.salvarUsuario(dto));
    }

    @GetMapping("/{email}")
    public ResponseEntity<UsuarioResponseDTO> buscaUsuarioPorEmail(@PathVariable("email") String email){
        return ResponseEntity.ok(service.buscarUsuarioPorEmail(email));
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> buscarTodosUsuarios(){
        return ResponseEntity.ok(service.buscaTodosUsuarios());
    }

    @DeleteMapping
    public ResponseEntity<Void> deletaUsuario(@RequestParam("email") String email){
        service.deletaUsuarioPorEmail(email);
        return ResponseEntity.ok().build();
    }
}
