package com.sistema.amaralinho_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UnidadeMedidaRequestDTO(
        @NotBlank
        @Size(max = 30)
        String nome,
        @NotBlank
        @Size(max = 10)
        String sigla
) {
}
