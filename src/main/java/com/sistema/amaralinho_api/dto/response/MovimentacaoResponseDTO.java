package com.sistema.amaralinho_api.dto.response;

import com.sistema.amaralinho_api.domain.entity.Movimentacoes;
import com.sistema.amaralinho_api.domain.enums.TipoMovimentacao;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public record MovimentacaoResponseDTO(
        Integer movimentacaoId,
        TipoMovimentacao tipoMovimentacao,
        BigDecimal quantidade,
        LocalDateTime dataHora,
        String motivo,
        Integer idProduto,
        Integer idUsuario
) {
    public MovimentacaoResponseDTO(Movimentacoes movimentacao) {
        this(
            movimentacao.getMovimentacaoId(),
            movimentacao.getTipo(),
            movimentacao.getQuantidade(),
            movimentacao.getDataHora(),
                movimentacao.getMotivo(),
                movimentacao.getIdProduto().getIdProduto(),
                movimentacao.getIdUsuario().getIdUsuario()
        );
    }
}
