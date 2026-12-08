package com.sistema.amaralinho_api.dto.response;


import com.sistema.amaralinho_api.domain.entity.Categorias;

public record CategoriasResponseDTO(
        Integer idCategoria,
        String nome
) {

        public CategoriasResponseDTO(Categorias categoria) {
                this(
                        categoria.getIdCategoria(),
                        categoria.getNome()
                );
        }
}
