package com.sistema.amaralinho_api.repository;

import com.sistema.amaralinho_api.domain.entity.Categorias;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CategoriasRepository extends JpaRepository<Categorias, Integer> {

    boolean existsByNomeIgnoreCase(String nome);

    boolean existsByNomeIgnoreCaseAndIdCategoriaNot(@NotBlank @Size(max = 60) String nome, Integer id);
}
