package com.javeiro.usuario.business;

import com.javeiro.usuario.business.DTO.UsuarioRequestDTO;
import com.javeiro.usuario.business.DTO.UsuarioResponseDTO;
import com.javeiro.usuario.business.mapstruct.UsuarioMapper;
import com.javeiro.usuario.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.hibernate.service.spi.InjectService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;

    public UsuarioResponseDTO salvarUsuario(UsuarioRequestDTO request){

        return mapper.paraResponseDTO(
                repository.save(
                        mapper.paraUsuarioEntity(request)
                )
        );
    }

    public List<UsuarioResponseDTO> buscaTodosUsuarios(){
        return mapper.paraListaUsuarioResponseDTO(
                repository.findAll()
        );
    }

    public UsuarioResponseDTO buscarUsuarioPorEmail(String email){
        return mapper.paraResponseDTO(repository.findByEmail(email));
    }

    public void deletaUsuarioPorEmail(String email){
        repository.deleteByEmail(email);
    }
}
