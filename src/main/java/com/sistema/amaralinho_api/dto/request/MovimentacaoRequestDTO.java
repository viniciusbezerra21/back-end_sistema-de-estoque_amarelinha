package com.sistema.amaralinho_api.dto.request;

import com.sistema.amaralinho_api.domain.enums.TipoMovimentacao;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record MovimentacaoRequestDTO(
        @NotNull
        TipoMovimentacao tipoMovimentacao,
        @NotNull
        @Positive
        BigDecimal quantidade,
        @Size(max = 255)
        String motivo,
        @NotNull
        Integer idProduto,
        @NotNull
        Integer idUsuario
        ) {
}
