package com.sistema.amaralinho_api.domain.entity;

import com.sistema.amaralinho_api.domain.enums.StatusEstoque;
import com.sistema.amaralinho_api.domain.enums.StatusValidade;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;


@Entity
@Table(name = "produtos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Produtos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProduto;
    private String nome;
    private String codigoBarras;
    private BigDecimal preco;
    private BigDecimal quantidadeEstoque = BigDecimal.ZERO;
    private BigDecimal estoqueMinimo = BigDecimal.ZERO;
    private LocalDate dataValidade;
    private String fotoUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_categoria", nullable = false)
    private Categorias categoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_unidade_medida", nullable = false)
    private UnidadeMedida unidadeMedida;

    @OneToMany(mappedBy = "idProduto")
    private List<Movimentacoes> movimentacoes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_situacao_produto", nullable = false)
    private SituacaoProduto situacaoProduto;

    @Transient
    private StatusEstoque statusEstoque;
    @Transient
    private StatusValidade statusValidade;
    @Transient
    private BigDecimal valorEmEstoque;

    public Produtos(String nome, String codigoBarras, BigDecimal preco, BigDecimal quantidadeEstoque, BigDecimal estoqueMinimo, LocalDate dataValidade, String fotoUrl, Categorias categoria, UnidadeMedida unidadeMedida, SituacaoProduto situacaoProduto) {
        this.nome = nome;
        this.codigoBarras = codigoBarras;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
        this.estoqueMinimo = estoqueMinimo;
        this.dataValidade = dataValidade;
        this.fotoUrl = fotoUrl;
        this.categoria = categoria;
        this.unidadeMedida = unidadeMedida;
        this.situacaoProduto = situacaoProduto;
    }

}
