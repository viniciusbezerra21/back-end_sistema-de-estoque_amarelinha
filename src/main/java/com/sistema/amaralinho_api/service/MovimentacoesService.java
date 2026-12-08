package com.sistema.amaralinho_api.service;

import com.sistema.amaralinho_api.domain.entity.Movimentacoes;
import com.sistema.amaralinho_api.domain.entity.Produtos;
import com.sistema.amaralinho_api.domain.entity.Usuario;
import com.sistema.amaralinho_api.domain.enums.TipoMovimentacao;
import com.sistema.amaralinho_api.dto.request.MovimentacaoRequestDTO;
import com.sistema.amaralinho_api.dto.response.MovimentacaoResponseDTO;
import com.sistema.amaralinho_api.exception.RecursoNaoEncontradoException;
import com.sistema.amaralinho_api.exception.RegraNegocioException;
import com.sistema.amaralinho_api.repository.MovimentacoesRepository;
import com.sistema.amaralinho_api.repository.ProdutosRepository;
import com.sistema.amaralinho_api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MovimentacoesService {
    private final MovimentacoesRepository movimentacoesRepository;
    private final ProdutosRepository produtosRepository;
    private final UsuarioRepository usuarioRepository;


    public MovimentacoesService(MovimentacoesRepository movimentacoesRepository, ProdutosRepository produtosRepository, UsuarioRepository usuarioRepository) {
        this.movimentacoesRepository = movimentacoesRepository;
        this.produtosRepository = produtosRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional(readOnly = true)
    public List<MovimentacaoResponseDTO> listarTudo() {
        return movimentacoesRepository.findAll().stream().map(MovimentacaoResponseDTO::new)
                .toList();
    }

    @Transactional(readOnly = true)
    public MovimentacaoResponseDTO buscarPorId(Integer id) {
        Movimentacoes movimentacao = movimentacoesRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Movimentação não encontrada com o id: " + id));

        return new MovimentacaoResponseDTO(movimentacao);
    }

    @Transactional(readOnly = true)
    public List<MovimentacaoResponseDTO> listarPorProduto(Integer idProduto) {
        Produtos produto = produtosRepository.findById(idProduto)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado com ID: " + idProduto));

        return movimentacoesRepository.findByIdProduto(produto)
                .stream()
                .map(MovimentacaoResponseDTO::new)
                .toList();
    }

    @Transactional
    public MovimentacaoResponseDTO registrar(MovimentacaoRequestDTO dto) {
        Produtos produto = produtosRepository.findById(dto.idProduto()).
                orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado."));

        Usuario usuario = usuarioRepository.findById(dto.idUsuario()).
                orElseThrow(() -> new RecursoNaoEncontradoException("Usuario não encontrado."));

        if (dto.tipoMovimentacao().equals(TipoMovimentacao.ENTRADA)) {
            produto.setQuantidadeEstoque(produto.getQuantidadeEstoque().add(dto.quantidade()));
        } else if (dto.tipoMovimentacao().equals(TipoMovimentacao.SAIDA)) {
            if (produto.getQuantidadeEstoque().compareTo(dto.quantidade()) < 0) {
                throw new RegraNegocioException("Estoque insuficiente. Saldo atual: " + produto.getQuantidadeEstoque());
            }

            produto.setQuantidadeEstoque(produto.getQuantidadeEstoque().subtract(dto.quantidade()));
        }

        Movimentacoes movimentacao = new Movimentacoes(dto.tipoMovimentacao(), dto.quantidade(), dto.motivo(), produto, usuario);
        Movimentacoes movimentacaoSalva = movimentacoesRepository.save(movimentacao);

        return new MovimentacaoResponseDTO(movimentacaoSalva);
    }

    @Transactional
    public void deletar(Integer id) {
        Movimentacoes movimentacao = movimentacoesRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Movimentação não encontrada com o id: " + id));

        Produtos produto = movimentacao.getIdProduto();

        if (movimentacao.getTipo() == TipoMovimentacao.ENTRADA) {
            if (produto.getQuantidadeEstoque().compareTo(movimentacao.getQuantidade()) < 0) {
                throw new RegraNegocioException("Não é possível estornar esta entrada pois parte do saldo já foi consumida.");
            }
            produto.setQuantidadeEstoque(produto.getQuantidadeEstoque().subtract(movimentacao.getQuantidade()));
        } else if (movimentacao.getTipo() == TipoMovimentacao.SAIDA) {
            produto.setQuantidadeEstoque(produto.getQuantidadeEstoque().add(movimentacao.getQuantidade()));
        }

        movimentacoesRepository.delete(movimentacao);
    }


}
