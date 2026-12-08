package com.sistema.amaralinho_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoriasRequestDTO(
        @NotBlank
        @Size(max = 60)
        String nome
) {
}
