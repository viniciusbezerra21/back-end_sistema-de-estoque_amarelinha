package com.sistema.amaralinho_api.controller;

import com.sistema.amaralinho_api.domain.entity.SituacaoProduto;
import com.sistema.amaralinho_api.domain.enums.TipoMovimentacao;
import com.sistema.amaralinho_api.dto.request.*;
import com.sistema.amaralinho_api.repository.SituacaoProdutoRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class FluxoEstoqueIntegrationTest {

    @Autowired
    private SituacaoProdutoRepository situacaoProdutoRepository;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Deve retornar 400 Bad Request ao tentar cadastrar usuário com nome em branco")
    void deveValidarCamposObrigatoriosUsuario() throws Exception {
        UsuarioRequestDTO dtoInvalido = new UsuarioRequestDTO("", "Matriz", "ADMIN");

        mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dtoInvalido)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.erro").value("Erro de validação"));
    }

    @Test
    @DisplayName("Deve executar fluxo completo: cadastros -> produto -> movimentação -> dashboard -> bloqueio FK")
    void deveExecutarFluxoCompletoComSucesso() throws Exception {
        // 1. Criar Usuário
        var usuarioReq = new UsuarioRequestDTO("Vinicius", "Matriz", "ADMIN");
        mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(usuarioReq)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Vinicius"));

        // 2. Criar Categoria e Unidade de Medida
        mockMvc.perform(post("/categorias")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new CategoriasRequestDTO("Bebidas"))))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/unidades-medida")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new UnidadeMedidaRequestDTO("Unidade", "un"))))
                .andExpect(status().isCreated());

        // 3. Criar Produto (confira se os parâmetros batem com a ordem exata do seu ProdutoRequestDTO)
        SituacaoProduto situacao = new SituacaoProduto();
        situacao.setNome("Disponível"); // ajuste o setter se o campo tiver outro nome (ex.: setDescricao)
        situacaoProdutoRepository.save(situacao);

        var produtoReq = new ProdutoRequestDTO(
                "Suco Laranja 1L",
                "7891234567890",
                new BigDecimal("8.00"),
                new BigDecimal("10.00"),
                new BigDecimal("3.00"),
                LocalDate.now().plusMonths(6),
                null,
                1,
                1,
                null
        );

        mockMvc.perform(post("/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(produtoReq)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.quantidadeEstoque").value(10.00));

        // 4. Registrar Saída válida
        var saidaReq = new MovimentacaoRequestDTO(
                TipoMovimentacao.SAIDA, new BigDecimal("4.00"), "Venda", 1, 1
        );

        mockMvc.perform(post("/movimentacoes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(saidaReq)))
                .andExpect(status().isCreated());

        // 5. Verificar Dashboard atualizado
        mockMvc.perform(get("/dashboard"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalProdutos").value(1))
                .andExpect(jsonPath("$.disponiveis").value(1))
                .andExpect(jsonPath("$.movimentacoesUltimos7Dias.length()").value(7))
                .andExpect(jsonPath("$.movimentacoesRecentes.length()").value(1));

        // 6. Testar bloqueio de exclusão de Categoria vinculada a Produto (409 Conflict)
        mockMvc.perform(delete("/categorias/1"))
                .andExpect(status().isConflict());
    }
}