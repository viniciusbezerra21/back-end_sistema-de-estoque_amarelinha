package com.sistema.amaralinho_api.repository;

import com.sistema.amaralinho_api.domain.entity.UnidadeMedida;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UnidadeMedidaRepository extends JpaRepository<UnidadeMedida, Integer> {
    boolean existsByNomeIgnoreCase(String nome);

    boolean existsBySiglaIgnoreCase(String sigla);

    boolean existsBySiglaIgnoreCaseAndIdUnidadeMedidaNot(String sigla, Integer idUnidadeMedida);


}
