package com.sistema.amaralinho_api.repository;

import com.sistema.amaralinho_api.domain.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}
