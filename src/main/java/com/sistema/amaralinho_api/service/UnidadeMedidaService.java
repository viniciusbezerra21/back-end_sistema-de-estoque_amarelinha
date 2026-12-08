package com.sistema.amaralinho_api.service;

import com.sistema.amaralinho_api.domain.entity.UnidadeMedida;
import com.sistema.amaralinho_api.dto.request.UnidadeMedidaRequestDTO;
import com.sistema.amaralinho_api.dto.response.UnidadeMedidaResponseDTO;
import com.sistema.amaralinho_api.exception.RecursoNaoEncontradoException;
import com.sistema.amaralinho_api.exception.RegraNegocioException;
import com.sistema.amaralinho_api.repository.UnidadeMedidaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UnidadeMedidaService {
    private final UnidadeMedidaRepository unidadeMedidaRepository;

    public UnidadeMedidaService(UnidadeMedidaRepository unidadeMedidaRepository) {
        this.unidadeMedidaRepository = unidadeMedidaRepository;
    }

    @Transactional(readOnly =  true)
    public List<UnidadeMedidaResponseDTO> listarTudo(){
        return unidadeMedidaRepository.findAll().stream().map(UnidadeMedidaResponseDTO::new).toList();
    }

    @Transactional(readOnly = true)
    public UnidadeMedidaResponseDTO buscarPorId(Integer id){
        return unidadeMedidaRepository.findById(id).map(UnidadeMedidaResponseDTO::new)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Unidade de medida não encontrada com ID: " + id));
    }

    @Transactional
    public UnidadeMedidaResponseDTO criar(UnidadeMedidaRequestDTO dto){
        if (unidadeMedidaRepository.existsByNomeIgnoreCase(dto.nome())) {
            throw new RegraNegocioException("Unidade de medida já existe.");
        }

        if (unidadeMedidaRepository.existsBySiglaIgnoreCase(dto.sigla())) {
            throw new RegraNegocioException("Sigla da unidade de medida já existe.");
        }


        UnidadeMedida unidadeMedida = new UnidadeMedida(dto.nome(), dto.sigla());
        UnidadeMedida unidadeMedidaSalva =  unidadeMedidaRepository.save(unidadeMedida);
        return new UnidadeMedidaResponseDTO(unidadeMedidaSalva);
    }

    @Transactional
    public UnidadeMedidaResponseDTO atualizar(Integer id, UnidadeMedidaRequestDTO dto){
        UnidadeMedida unidadeMedida = unidadeMedidaRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Unidade de medida inexistente."));

        if (unidadeMedidaRepository.existsByNomeIgnoreCase(dto.nome())) {
            throw new RegraNegocioException("Unidade de medida já existe.");
        }

        if (unidadeMedidaRepository.existsBySiglaIgnoreCaseAndIdUnidadeMedidaNot(dto.sigla(), id)) {
            throw new RegraNegocioException("Unidade de medida já existe.");
        }
        unidadeMedida.setNome(dto.nome());
        unidadeMedida.setSigla(dto.sigla());
        return new UnidadeMedidaResponseDTO(unidadeMedida);
    }

    @Transactional
    public void deletar(Integer id){
        UnidadeMedida unidadeMedida = unidadeMedidaRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Unidade de medida inexistente."));
        unidadeMedidaRepository.delete(unidadeMedida);
    }

}
