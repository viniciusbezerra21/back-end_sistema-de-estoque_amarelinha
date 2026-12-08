package com.sistema.amaralinho_api.service;

import com.sistema.amaralinho_api.domain.entity.Movimentacoes;
import com.sistema.amaralinho_api.domain.enums.StatusEstoque;
import com.sistema.amaralinho_api.domain.enums.StatusValidade;
import com.sistema.amaralinho_api.domain.enums.TipoMovimentacao;
import com.sistema.amaralinho_api.dto.response.DashboardResponseDTO;
import com.sistema.amaralinho_api.dto.response.MovimentacaoDiariaDTO;
import com.sistema.amaralinho_api.dto.response.MovimentacaoResponseDTO;
import com.sistema.amaralinho_api.dto.response.ProdutoResponseDTO;
import com.sistema.amaralinho_api.repository.MovimentacoesRepository;
import com.sistema.amaralinho_api.repository.ProdutosRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class DashboardService {

    private final ProdutosRepository produtosRepository;
    private final MovimentacoesRepository movimentacoesRepository;

    public DashboardService(ProdutosRepository produtosRepository, MovimentacoesRepository movimentacoesRepository) {
        this.produtosRepository = produtosRepository;
        this.movimentacoesRepository = movimentacoesRepository;
    }

    @Transactional(readOnly = true)
    public DashboardResponseDTO obterResumo() {
        List<ProdutoResponseDTO> produtos = produtosRepository.findAll()
                .stream()
                .map(ProdutoResponseDTO::new)
                .toList();

        long totalProdutos = produtos.size();
        long disponiveis = produtos.stream().filter(p -> p.statusEstoque() == StatusEstoque.NORMAL).count();
        long estoqueBaixo = produtos.stream().filter(p -> p.statusEstoque() == StatusEstoque.BAIXO).count();
        long esgotados = produtos.stream().filter(p -> p.statusEstoque() == StatusEstoque.ESGOTADO).count();
        long proximosVencimento = produtos.stream().filter(p -> p.statusValidade() == StatusValidade.PROXIMO_VENCIMENTO).count();
        long vencidos = produtos.stream().filter(p -> p.statusValidade() == StatusValidade.VENCIDO).count();

        BigDecimal valorTotalEmEstoque = produtos.stream()
                .map(ProdutoResponseDTO::valorEmEstoque)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        List<MovimentacaoDiariaDTO> grafico7Dias = calcularGraficoUltimos7Dias();

        List<MovimentacaoResponseDTO> recentes = movimentacoesRepository.findTop5ByOrderByDataHoraDesc()
                .stream()
                .map(MovimentacaoResponseDTO::new)
                .toList();

        return new DashboardResponseDTO(
                totalProdutos,
                disponiveis,
                estoqueBaixo,
                esgotados,
                proximosVencimento,
                vencidos,
                valorTotalEmEstoque,
                grafico7Dias,
                recentes
        );
    }

    private List<MovimentacaoDiariaDTO> calcularGraficoUltimos7Dias() {
        LocalDate hoje = LocalDate.now();
        LocalDate seteDiasAtras = hoje.minusDays(6);
        LocalDateTime inicioPeriodo = seteDiasAtras.atStartOfDay();

        List<Movimentacoes> movimentacoes = movimentacoesRepository.findByDataHoraGreaterThanEqual(inicioPeriodo);
        List<MovimentacaoDiariaDTO> resultado = new ArrayList<>();

        for (int i = 0; i < 7; i++) {
            LocalDate dia = seteDiasAtras.plusDays(i);

            BigDecimal entradas = movimentacoes.stream()
                    .filter(m -> m.getDataHora().toLocalDate().equals(dia) && m.getTipo() == TipoMovimentacao.ENTRADA)
                    .map(Movimentacoes::getQuantidade)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal saidas = movimentacoes.stream()
                    .filter(m -> m.getDataHora().toLocalDate().equals(dia) && m.getTipo() == TipoMovimentacao.SAIDA)
                    .map(Movimentacoes::getQuantidade)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            resultado.add(new MovimentacaoDiariaDTO(dia, entradas, saidas));
        }

        return resultado;
    }
}