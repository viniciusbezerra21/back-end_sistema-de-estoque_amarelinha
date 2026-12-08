package com.sistema.amaralinho_api.service;

import com.sistema.amaralinho_api.domain.entity.Categorias;
import com.sistema.amaralinho_api.dto.request.CategoriasRequestDTO;
import com.sistema.amaralinho_api.dto.response.CategoriasResponseDTO;
import com.sistema.amaralinho_api.exception.RecursoNaoEncontradoException;
import com.sistema.amaralinho_api.exception.RegraNegocioException;
import com.sistema.amaralinho_api.repository.CategoriasRepository;
import com.sistema.amaralinho_api.repository.ProdutosRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriasService {
    private final CategoriasRepository categoriasRepository;
    private final ProdutosRepository produtosRepository;

    public CategoriasService(CategoriasRepository categoriasRepository, ProdutosRepository produtosRepository) {
        this.categoriasRepository = categoriasRepository;
        this.produtosRepository = produtosRepository;
    }

    @Transactional(readOnly =  true)
    public List<CategoriasResponseDTO> listarTudo(){
        return categoriasRepository.findAll().stream().map(CategoriasResponseDTO::new).toList();
    }

    @Transactional(readOnly = true)
    public CategoriasResponseDTO buscarPorId(Integer id){
        return categoriasRepository.findById(id).map(CategoriasResponseDTO::new)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada com ID: " + id));
    }

    @Transactional
    public CategoriasResponseDTO criar(CategoriasRequestDTO dto){
        if (categoriasRepository.existsByNomeIgnoreCase(dto.nome())) {
            throw new RegraNegocioException("Categoria já existe.");
        }

        Categorias categoria = new Categorias(dto.nome());
        Categorias categoriaSalva =  categoriasRepository.save(categoria);
        return new CategoriasResponseDTO(categoriaSalva);
    }

    @Transactional
    public CategoriasResponseDTO atualizar(Integer id, CategoriasRequestDTO dto){
        Categorias categoria = categoriasRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Categoria inexistente."));

        if (categoriasRepository.existsByNomeIgnoreCaseAndIdCategoriaNot(dto.nome(), id)) {
            throw new RegraNegocioException("Categoria já existe.");
        }

        categoria.setNome(dto.nome());
        return new CategoriasResponseDTO(categoria);
    }

    @Transactional
    public void deletar(Integer id) {
        Categorias categoria = categoriasRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada."));

        if (produtosRepository.existsByCategoriaIdCategoria(id)) {
            throw new DataIntegrityViolationException("Não é possível excluir categoria vinculada a produtos.");
        }

        categoriasRepository.delete(categoria);
    }
}
