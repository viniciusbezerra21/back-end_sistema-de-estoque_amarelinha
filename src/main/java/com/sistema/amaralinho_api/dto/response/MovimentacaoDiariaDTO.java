package com.sistema.amaralinho_api.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MovimentacaoDiariaDTO(
        LocalDate data,
        BigDecimal totalEntradas,
        BigDecimal totalSaidas
) {
}