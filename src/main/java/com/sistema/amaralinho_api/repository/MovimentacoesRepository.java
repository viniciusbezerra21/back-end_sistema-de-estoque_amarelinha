package com.sistema.amaralinho_api.repository;

import com.sistema.amaralinho_api.domain.entity.Movimentacoes;
import com.sistema.amaralinho_api.domain.entity.Produtos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface MovimentacoesRepository extends JpaRepository<Movimentacoes, Integer> {


    List<Movimentacoes> findByIdProduto(Produtos produto);

    List<Movimentacoes> findByDataHoraGreaterThanEqual(LocalDateTime dataInicio);

    List<Movimentacoes> findTop5ByOrderByDataHoraDesc();


}