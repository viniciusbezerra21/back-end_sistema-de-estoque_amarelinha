package com.sistema.amaralinho_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioRequestDTO(
        @NotBlank
        @Size(max = 100)
        String nome,
        @NotBlank
        @Size(max = 50)
        String unidadeLoja,
        @NotBlank
        @Size(max = 30)
        String perfil
) {
}
