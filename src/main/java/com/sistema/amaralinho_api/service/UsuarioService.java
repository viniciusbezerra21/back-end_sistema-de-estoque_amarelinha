package com.sistema.amaralinho_api.service;

import com.sistema.amaralinho_api.domain.entity.Usuario;
import com.sistema.amaralinho_api.dto.request.UsuarioRequestDTO;
import com.sistema.amaralinho_api.dto.response.UsuarioResponseDTO;
import com.sistema.amaralinho_api.exception.RecursoNaoEncontradoException;
import com.sistema.amaralinho_api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional(readOnly =  true)
    public List<UsuarioResponseDTO> listarTudo(){
        return usuarioRepository.findAll().stream().map(UsuarioResponseDTO::new).toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO buscarPorId(Integer id){
        return usuarioRepository.findById(id).map(UsuarioResponseDTO::new)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado com ID: " + id));
    }

    @Transactional
    public UsuarioResponseDTO criar(UsuarioRequestDTO dto){

        Usuario usuario = new Usuario(dto.nome(), dto.unidadeLoja(), dto.perfil());
        Usuario usuarioSalvo =  usuarioRepository.save(usuario);
        return new UsuarioResponseDTO(usuarioSalvo);
    }

    @Transactional
    public UsuarioResponseDTO atualizar(Integer id, UsuarioRequestDTO dto){
        Usuario usuario = usuarioRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Usuário inexistente."));

        usuario.setNome(dto.nome());
        usuario.setNome(dto.unidadeLoja());
        usuario.setPerfil(dto.perfil());
        return new UsuarioResponseDTO(usuario);
    }

    @Transactional
    public void deletar(Integer id){
        Usuario usuario = usuarioRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Usuário inexistente."));
        usuarioRepository.delete(usuario);
    }

}
