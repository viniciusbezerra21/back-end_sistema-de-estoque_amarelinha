package com.sistema.amaralinho_api.dto.response;

import com.sistema.amaralinho_api.domain.entity.Produtos;
import com.sistema.amaralinho_api.domain.enums.StatusEstoque;
import com.sistema.amaralinho_api.domain.enums.StatusValidade;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ProdutoResponseDTO(
        Integer idProduto,
        String nome,
        String codigoBarras,
        BigDecimal preco,
        BigDecimal quantidadeEstoque,
        BigDecimal estoqueMinimo,

        LocalDate dataValidade,
        String fotoUrl,
        Integer idCategoria,
        Integer idUnidadeMedida,
        Integer idSituacaoProduto,
        StatusEstoque statusEstoque,
        StatusValidade statusValidade,
        BigDecimal valorEmEstoque
) {
    private static BigDecimal calcularValorEmEstoque(BigDecimal preco, BigDecimal quantidadeEstoque) {
        return preco.multiply(quantidadeEstoque);
    }

    private static StatusEstoque calcularStatusEstoque(BigDecimal quantidadeEstoque, BigDecimal estoqueMinimo) {
        if (quantidadeEstoque.compareTo(BigDecimal.ZERO) <= 0) {
            return StatusEstoque.ESGOTADO;
        }

        if (quantidadeEstoque.compareTo(estoqueMinimo) <= 0) {
            return StatusEstoque.BAIXO;
        } else  {
            return StatusEstoque.NORMAL;
        }
    }

    private static StatusValidade calcularStatusValidade(LocalDate dataValidade) {
        if (dataValidade == null) {
            return StatusValidade.SEM_VALIDADE;
        }

        LocalDate hoje = LocalDate.now();

        if (dataValidade.isBefore(hoje)) {
            return StatusValidade.VENCIDO;
        }

        if (!dataValidade.isAfter(hoje.plusDays(30))) {
            return StatusValidade.PROXIMO_VENCIMENTO;
        }

        return StatusValidade.VALIDO;
    }




    public ProdutoResponseDTO(Produtos produto) {
        this(
                produto.getIdProduto(),
                produto.getNome(),
                produto.getCodigoBarras(),
                produto.getPreco(),
                produto.getQuantidadeEstoque(),
                produto.getEstoqueMinimo(),
                produto.getDataValidade(),
                produto.getFotoUrl(),
                produto.getCategoria().getIdCategoria(),
                produto.getUnidadeMedida().getIdUnidadeMedida(),
                produto.getSituacaoProduto().getIdSituacaoProduto(),
                calcularStatusEstoque(produto.getQuantidadeEstoque(), produto.getEstoqueMinimo()),
                calcularStatusValidade(produto.getDataValidade()),
                calcularValorEmEstoque(produto.getPreco(), produto.getQuantidadeEstoque())
        );
    }
}
