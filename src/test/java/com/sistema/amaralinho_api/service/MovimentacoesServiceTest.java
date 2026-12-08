package com.sistema.amaralinho_api.service;

import com.sistema.amaralinho_api.domain.entity.Movimentacoes;
import com.sistema.amaralinho_api.domain.entity.Produtos;
import com.sistema.amaralinho_api.domain.entity.Usuario;
import com.sistema.amaralinho_api.domain.enums.TipoMovimentacao;
import com.sistema.amaralinho_api.dto.request.MovimentacaoRequestDTO;
import com.sistema.amaralinho_api.exception.RegraNegocioException;
import com.sistema.amaralinho_api.repository.MovimentacoesRepository;
import com.sistema.amaralinho_api.repository.ProdutosRepository;
import com.sistema.amaralinho_api.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MovimentacoesServiceTest {

    @Mock
    private MovimentacoesRepository movimentacoesRepository;

    @Mock
    private ProdutosRepository produtosRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private MovimentacoesService movimentacoesService;

    private Produtos produto;
    private Usuario usuario;

    @BeforeEach
    void setup() {
        produto = new Produtos();
        produto.setIdProduto(1);
        produto.setNome("Coca-Cola 2L");
        produto.setQuantidadeEstoque(new BigDecimal("10.00"));

        usuario = new Usuario("Vinicius", "Matriz", "ADMIN");
        usuario.setIdUsuario(1);
    }

    @Test
    @DisplayName("Deve somar ao estoque quando registrar uma ENTRADA")
    void deveSomarEstoqueNaEntrada() {
        MovimentacaoRequestDTO dto = new MovimentacaoRequestDTO(
                TipoMovimentacao.ENTRADA, new BigDecimal("5.00"), "Compra", 1, 1
        );

        when(produtosRepository.findById(1)).thenReturn(Optional.of(produto));
        when(usuarioRepository.findById(1)).thenReturn(Optional.of(usuario));
        when(movimentacoesRepository.save(any(Movimentacoes.class))).thenAnswer(inv -> inv.getArgument(0));

        movimentacoesService.registrar(dto);

        assertEquals(new BigDecimal("15.00"), produto.getQuantidadeEstoque());
        verify(movimentacoesRepository, times(1)).save(any(Movimentacoes.class));
    }

    @Test
    @DisplayName("Deve lançar RegraNegocioException quando SAIDA for maior que o saldo")
    void deveBloquearSaidaSemEstoqueSuficiente() {
        MovimentacaoRequestDTO dto = new MovimentacaoRequestDTO(
                TipoMovimentacao.SAIDA, new BigDecimal("25.00"), "Venda", 1, 1
        );

        when(produtosRepository.findById(1)).thenReturn(Optional.of(produto));
        when(usuarioRepository.findById(1)).thenReturn(Optional.of(usuario));

        assertThrows(RegraNegocioException.class, () -> movimentacoesService.registrar(dto));
        assertEquals(new BigDecimal("10.00"), produto.getQuantidadeEstoque());
        verify(movimentacoesRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve estornar o saldo corretamente ao deletar uma SAIDA")
    void deveEstornarSaldoAoDeletarSaida() {
        Movimentacoes movimentacao = new Movimentacoes(
                TipoMovimentacao.SAIDA, new BigDecimal("4.00"), "Venda", produto, usuario
        );
        movimentacao.setMovimentacaoId(10);

        when(movimentacoesRepository.findById(10)).thenReturn(Optional.of(movimentacao));

        movimentacoesService.deletar(10);

        assertEquals(new BigDecimal("14.00"), produto.getQuantidadeEstoque());
        verify(movimentacoesRepository).delete(movimentacao);
    }
}