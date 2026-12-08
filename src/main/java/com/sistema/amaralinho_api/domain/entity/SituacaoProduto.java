package com.sistema.amaralinho_api.domain.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "situacao_produto")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SituacaoProduto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idSituacaoProduto;
    private String nome;
}
