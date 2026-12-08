package com.sistema.amaralinho_api.service;

import com.sistema.amaralinho_api.domain.entity.Categorias;
import com.sistema.amaralinho_api.domain.entity.Produtos;
import com.sistema.amaralinho_api.domain.entity.SituacaoProduto;
import com.sistema.amaralinho_api.domain.entity.UnidadeMedida;
import com.sistema.amaralinho_api.dto.request.ProdutoRequestDTO;
import com.sistema.amaralinho_api.dto.response.ProdutoResponseDTO;
import com.sistema.amaralinho_api.exception.RecursoNaoEncontradoException;
import com.sistema.amaralinho_api.exception.RegraNegocioException;
import com.sistema.amaralinho_api.repository.CategoriasRepository;
import com.sistema.amaralinho_api.repository.ProdutosRepository;
import com.sistema.amaralinho_api.repository.SituacaoProdutoRepository;
import com.sistema.amaralinho_api.repository.UnidadeMedidaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProdutoService {
    private final ProdutosRepository produtosRepository;
    private final CategoriasRepository categoriasRepository;
    private final UnidadeMedidaRepository unidadeMedidaRepository;
    private final SituacaoProdutoRepository situacaoProdutoRepository;

    public ProdutoService(ProdutosRepository produtosRepository, CategoriasRepository categoriasRepository, UnidadeMedidaRepository unidadeMedidaRepository, SituacaoProdutoRepository situacaoProdutoRepository) {
        this.produtosRepository = produtosRepository;
        this.categoriasRepository = categoriasRepository;
        this.unidadeMedidaRepository = unidadeMedidaRepository;
        this.situacaoProdutoRepository = situacaoProdutoRepository;
    }


    @Transactional(readOnly = true)
    public List<ProdutoResponseDTO> listarTudo() {
        return produtosRepository.findAll()
                .stream()
                .map(ProdutoResponseDTO::new)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProdutoResponseDTO buscarPorId(Integer id) {
        Produtos produto = produtosRepository.findById(id).
                orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado com o id: " + id));
        return new ProdutoResponseDTO(produto);
    }

    @Transactional
    public ProdutoResponseDTO criar(ProdutoRequestDTO dto) {
        if (produtosRepository.existsByCodigoBarras((dto.codigoBarras()))) {
            throw new RegraNegocioException("Código de barras já cadastrado.");
        }

        Categorias categoria = categoriasRepository.findById(dto.idCategoria()).orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada"));
        UnidadeMedida unidadeMedida =  unidadeMedidaRepository.findById(dto.idUnidadeMedida()).orElseThrow(() -> new RecursoNaoEncontradoException("Unidade de medida nãlo encontrada."));
        Integer idSituacao = dto.idSituacaoProduto() != null ? dto.idSituacaoProduto() : 1;

        SituacaoProduto situacaoProduto = situacaoProdutoRepository.findById(idSituacao)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Situação do produto não encontrada."));

        Produtos produto = new Produtos(
                dto.nome(),
                dto.codigoBarras(),
                dto.preco(),
                dto.quantidadeEstoque(),
                dto.estoqueMinimo(),
                dto.dataValidade(),
                dto.fotoUrl(),
                categoria,
                unidadeMedida,
                situacaoProduto);

        Produtos produtoSalvo = produtosRepository.save(produto);
        return new ProdutoResponseDTO(produtoSalvo);
    }

    @Transactional
    public ProdutoResponseDTO atualizar(Integer id, ProdutoRequestDTO dto) {
        Produtos produto = produtosRepository.findById(id).
                orElseThrow(() -> new RecursoNaoEncontradoException("Produto não constado na base de dados."));

        Categorias categoria = categoriasRepository.
                findById(dto.idCategoria()).orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não exite."));

        UnidadeMedida unidadeMedida = unidadeMedidaRepository.
                findById(dto.idUnidadeMedida()).orElseThrow(() -> new RecursoNaoEncontradoException("Unidade de medida não exite."));


        if (dto.idSituacaoProduto() != null) {
            SituacaoProduto situacaoProduto = situacaoProdutoRepository.findById(dto.idSituacaoProduto()).
                    orElseThrow(() -> new RecursoNaoEncontradoException("Impossivel alterar a situação do produto."));

            produto.setSituacaoProduto(situacaoProduto);
        }

        if (produtosRepository.existsByCodigoBarrasAndIdProdutoNot(dto.codigoBarras(), id)) {
            throw new RegraNegocioException("Já existe um produto com este código de barras.");
        }

        produto.setNome(dto.nome());
        produto.setCodigoBarras(dto.codigoBarras());
        produto.setPreco(dto.preco());
        produto.setEstoqueMinimo(dto.estoqueMinimo());
        produto.setDataValidade(dto.dataValidade());
        produto.setFotoUrl(dto.fotoUrl());
        produto.setCategoria(categoria);
        produto.setUnidadeMedida(unidadeMedida);

        return new ProdutoResponseDTO(produto);
    }

    @Transactional
    public void deletar(Integer id) {
        Produtos produto = produtosRepository.findById(id).
                orElseThrow(() -> new RecursoNaoEncontradoException("Produto não existente."));
        produtosRepository.delete(produto);
    }

}
