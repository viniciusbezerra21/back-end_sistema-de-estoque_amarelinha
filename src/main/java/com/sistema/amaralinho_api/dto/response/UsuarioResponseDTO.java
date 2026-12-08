package com.sistema.amaralinho_api.dto.response;

import com.sistema.amaralinho_api.domain.entity.Usuario;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioResponseDTO(
        Integer idUsuario,
        String nome,
        String unidadeLoja,
        String perfil
) {
    public UsuarioResponseDTO(Usuario usuario) {
        this(
                usuario.getIdUsuario(),
                usuario.getNome(),
                usuario.getUnidadeLoja(),
                usuario.getPerfil()
        );
    }
}
