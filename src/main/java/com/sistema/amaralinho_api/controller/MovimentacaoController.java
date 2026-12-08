package com.sistema.amaralinho_api.controller;

import com.sistema.amaralinho_api.dto.request.MovimentacaoRequestDTO;
import com.sistema.amaralinho_api.dto.response.MovimentacaoResponseDTO;
import com.sistema.amaralinho_api.service.MovimentacoesService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/movimentacoes")
public class MovimentacaoController {

    private final MovimentacoesService movimentacoesService;

    public MovimentacaoController(MovimentacoesService movimentacoesService) {
        this.movimentacoesService = movimentacoesService;
    }

    @GetMapping
    public ResponseEntity<List<MovimentacaoResponseDTO>> listarTudo() {
        return ResponseEntity.ok(movimentacoesService.listarTudo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovimentacaoResponseDTO> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(movimentacoesService.buscarPorId(id));
    }

    @GetMapping("/produto/{idProduto}")
    public ResponseEntity<List<MovimentacaoResponseDTO>> listarPorProduto(@PathVariable Integer idProduto) {
        return ResponseEntity.ok(movimentacoesService.listarPorProduto(idProduto));
    }

    @PostMapping
    public ResponseEntity<MovimentacaoResponseDTO> registrar(
            @RequestBody @Valid MovimentacaoRequestDTO dto,
            UriComponentsBuilder uriBuilder
    ) {
        MovimentacaoResponseDTO registrada = movimentacoesService.registrar(dto);
        URI uri = uriBuilder.path("/movimentacoes/{id}").buildAndExpand(registrada.movimentacaoId()).toUri();
        return ResponseEntity.created(uri).body(registrada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        movimentacoesService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}