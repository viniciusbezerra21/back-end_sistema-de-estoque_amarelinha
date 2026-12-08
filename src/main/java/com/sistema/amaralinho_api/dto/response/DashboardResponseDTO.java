package com.sistema.amaralinho_api.dto.response;

import java.math.BigDecimal;
import java.util.List;

public record DashboardResponseDTO(
        long totalProdutos,
        long disponiveis,
        long estoqueBaixo,
        long esgotados,
        long proximosVencimento,
        long vencidos,
        BigDecimal valorTotalEmEstoque,
        List<MovimentacaoDiariaDTO> movimentacoesUltimos7Dias,
        List<MovimentacaoResponseDTO> movimentacoesRecentes
) {
}