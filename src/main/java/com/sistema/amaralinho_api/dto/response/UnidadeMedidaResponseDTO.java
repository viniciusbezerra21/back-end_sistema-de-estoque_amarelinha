package com.sistema.amaralinho_api.dto.response;

import com.sistema.amaralinho_api.domain.entity.UnidadeMedida;


public record UnidadeMedidaResponseDTO(
        Integer idUnidadeMedida,
        String nome,
        String sigla
) {
    public UnidadeMedidaResponseDTO(UnidadeMedida unidadeMedida){
        this(
                unidadeMedida.getIdUnidadeMedida(),
                unidadeMedida.getNome(),
                unidadeMedida.getSigla()
        );
    }


}
