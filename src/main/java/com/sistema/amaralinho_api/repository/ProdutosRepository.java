package com.sistema.amaralinho_api.repository;

import com.sistema.amaralinho_api.domain.entity.Produtos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutosRepository extends JpaRepository<Produtos, Integer> {
    boolean existsByCodigoBarras(String codigoBarras);

    boolean existsByCodigoBarrasAndIdProdutoNot(String codigoBarras, Integer idProduto);

    boolean existsByCategoriaIdCategoria(Integer idCategoria);
    boolean existsByUnidadeMedidaIdUnidadeMedida(Integer idUnidadeMedida);
}
