package com.sistema.amaralinho_api.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ProdutoRequestDTO(
        @NotBlank
        @Size(max = 120)
        String nome,
        @NotBlank
        @Size(max = 120)
        String codigoBarras,
        @NotNull
        @Positive
        BigDecimal preco,
        @NotNull
        @PositiveOrZero
        BigDecimal quantidadeEstoque,
        @NotNull
        @PositiveOrZero
        BigDecimal estoqueMinimo,

        LocalDate dataValidade,
        String fotoUrl,
        @NotNull
        Integer idCategoria,
        @NotNull
        Integer idUnidadeMedida,

        Integer idSituacaoProduto
) {
}
