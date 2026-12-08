package com.sistema.amaralinho_api.exception;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErroResponseDTO(
        LocalDateTime timestamp,
        int status,
        String erro,
        String mensagem,
        String caminho,
        List<CampoErro> campos
) {
    public ErroResponseDTO(int status, String erro, String mensagem, String caminho) {
        this(LocalDateTime.now(), status, erro, mensagem, caminho, null);
    }

    public ErroResponseDTO(int status, String erro, String mensagem, String caminho, List<CampoErro> campos) {
        this(LocalDateTime.now(), status, erro, mensagem, caminho, campos);
    }

    public record CampoErro(String campo, String mensagem) {}
}