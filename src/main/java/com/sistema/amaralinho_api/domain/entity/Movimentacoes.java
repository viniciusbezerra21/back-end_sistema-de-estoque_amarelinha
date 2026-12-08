package com.sistema.amaralinho_api.domain.entity;

import com.sistema.amaralinho_api.domain.enums.TipoMovimentacao;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "movimentacoes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Movimentacoes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer movimentacaoId;
    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "ENUM('ENTRADA', 'SAIDA')", nullable = false)
    private TipoMovimentacao tipo;
    private BigDecimal quantidade = BigDecimal.ZERO;
    private LocalDateTime dataHora;
    private String motivo;

    @ManyToOne(fetch = FetchType.LAZY)

    @JoinColumn(name = "id_produto", nullable = false)
    private Produtos idProduto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario idUsuario;

    public Movimentacoes(TipoMovimentacao tipoMovimentacao, BigDecimal quantidade, String motivo, Produtos produto, Usuario usuario) {
        this.tipo = tipoMovimentacao;
        this.quantidade = quantidade;
        this.motivo = motivo;
        this.idProduto = produto;
        this.idUsuario = usuario;

    }

    @PrePersist
    protected void aoSalvar() {
        if(dataHora == null) {
            this.dataHora = LocalDateTime.now();
        }
    }
}

