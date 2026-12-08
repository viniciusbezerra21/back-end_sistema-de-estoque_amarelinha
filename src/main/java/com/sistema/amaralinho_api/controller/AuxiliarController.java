package com.sistema.amaralinho_api.controller;

import com.sistema.amaralinho_api.dto.request.CategoriasRequestDTO;
import com.sistema.amaralinho_api.dto.request.UnidadeMedidaRequestDTO;
import com.sistema.amaralinho_api.dto.request.UsuarioRequestDTO;
import com.sistema.amaralinho_api.dto.response.CategoriasResponseDTO;
import com.sistema.amaralinho_api.dto.response.UnidadeMedidaResponseDTO;
import com.sistema.amaralinho_api.dto.response.UsuarioResponseDTO;
import com.sistema.amaralinho_api.service.CategoriasService;
import com.sistema.amaralinho_api.service.UnidadeMedidaService;
import com.sistema.amaralinho_api.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
public class AuxiliarController {

    private final CategoriasService categoriasService;
    private final UnidadeMedidaService unidadeMedidaService;
    private final UsuarioService usuarioService;

    public AuxiliarController(
            CategoriasService categoriasService,
            UnidadeMedidaService unidadeMedidaService,
            UsuarioService usuarioService
    ) {
        this.categoriasService = categoriasService;
        this.unidadeMedidaService = unidadeMedidaService;
        this.usuarioService = usuarioService;
    }

    // ==================== CATEGORIAS ====================

    @GetMapping("/categorias")
    public ResponseEntity<List<CategoriasResponseDTO>> listarCategorias() {
        return ResponseEntity.ok(categoriasService.listarTudo());
    }

    @GetMapping("/categorias/{id}")
    public ResponseEntity<CategoriasResponseDTO> buscarCategoriaPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(categoriasService.buscarPorId(id));
    }

    @PostMapping("/categorias")
    public ResponseEntity<CategoriasResponseDTO> criarCategoria(
            @RequestBody @Valid CategoriasRequestDTO dto,
            UriComponentsBuilder uriBuilder
    ) {
        CategoriasResponseDTO criada = categoriasService.criar(dto);
        URI uri = uriBuilder.path("/categorias/{id}").buildAndExpand(criada.idCategoria()).toUri();
        return ResponseEntity.created(uri).body(criada);
    }

    @PutMapping("/categorias/{id}")
    public ResponseEntity<CategoriasResponseDTO> atualizarCategoria(
            @PathVariable Integer id,
            @RequestBody @Valid CategoriasRequestDTO dto
    ) {
        return ResponseEntity.ok(categoriasService.atualizar(id, dto));
    }

    @DeleteMapping("/categorias/{id}")
    public ResponseEntity<Void> deletarCategoria(@PathVariable Integer id) {
        categoriasService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    // ==================== UNIDADES DE MEDIDA ====================

    @GetMapping("/unidades-medida")
    public ResponseEntity<List<UnidadeMedidaResponseDTO>> listarUnidadesMedida() {
        return ResponseEntity.ok(unidadeMedidaService.listarTudo());
    }

    @GetMapping("/unidades-medida/{id}")
    public ResponseEntity<UnidadeMedidaResponseDTO> buscarUnidadeMedidaPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(unidadeMedidaService.buscarPorId(id));
    }

    @PostMapping("/unidades-medida")
    public ResponseEntity<UnidadeMedidaResponseDTO> criarUnidadeMedida(
            @RequestBody @Valid UnidadeMedidaRequestDTO dto,
            UriComponentsBuilder uriBuilder
    ) {
        UnidadeMedidaResponseDTO criada = unidadeMedidaService.criar(dto);
        URI uri = uriBuilder.path("/unidades-medida/{id}").buildAndExpand(criada.idUnidadeMedida()).toUri();
        return ResponseEntity.created(uri).body(criada);
    }

    @PutMapping("/unidades-medida/{id}")
    public ResponseEntity<UnidadeMedidaResponseDTO> atualizarUnidadeMedida(
            @PathVariable Integer id,
            @RequestBody @Valid UnidadeMedidaRequestDTO dto
    ) {
        return ResponseEntity.ok(unidadeMedidaService.atualizar(id, dto));
    }

    @DeleteMapping("/unidades-medida/{id}")
    public ResponseEntity<Void> deletarUnidadeMedida(@PathVariable Integer id) {
        unidadeMedidaService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    // ==================== USUÁRIOS ====================

    @GetMapping("/usuarios")
    public ResponseEntity<List<UsuarioResponseDTO>> listarUsuarios() {
        return ResponseEntity.ok(usuarioService.listarTudo());
    }

    @GetMapping("/usuarios/{id}")
    public ResponseEntity<UsuarioResponseDTO> buscarUsuarioPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(usuarioService.buscarPorId(id));
    }

    @PostMapping("/usuarios")
    public ResponseEntity<UsuarioResponseDTO> criarUsuario(
            @RequestBody @Valid UsuarioRequestDTO dto,
            UriComponentsBuilder uriBuilder
    ) {
        UsuarioResponseDTO criado = usuarioService.criar(dto);
        URI uri = uriBuilder.path("/usuarios/{id}").buildAndExpand(criado.idUsuario()).toUri();
        return ResponseEntity.created(uri).body(criado);
    }

    @PutMapping("/usuarios/{id}")
    public ResponseEntity<UsuarioResponseDTO> atualizarUsuario(
            @PathVariable Integer id,
            @RequestBody @Valid UsuarioRequestDTO dto
    ) {
        return ResponseEntity.ok(usuarioService.atualizar(id, dto));
    }

    @DeleteMapping("/usuarios/{id}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable Integer id) {
        usuarioService.deletar(id);
        return ResponseEntity.noContent().build();
    }

}