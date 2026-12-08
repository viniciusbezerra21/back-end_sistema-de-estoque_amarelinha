package com.sistema.amaralinho_api.domain.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idUsuario;
    private String nome;
    private String unidadeLoja;
    private String perfil;

    public Usuario(String nome, String unidadeLoja, String perfil) {
        this.nome = nome;
        this.unidadeLoja = unidadeLoja;
        this.perfil = perfil;
    }
}


