CREATE TABLE usuario (
                         id_usuario INT AUTO_INCREMENT PRIMARY KEY,
                         nome VARCHAR(100) NOT NULL,
                         perfil VARCHAR(50) NOT NULL,
                         unidade_loja VARCHAR(100) NOT NULL
);

CREATE TABLE categorias (
                            id_categoria INT AUTO_INCREMENT PRIMARY KEY,
                            nome VARCHAR(60) NOT NULL
);

CREATE TABLE unidade_medida (
                                id_unidade_medida INT AUTO_INCREMENT PRIMARY KEY,
                                nome VARCHAR(30) NOT NULL,
                                sigla VARCHAR(10) NOT NULL
);

CREATE TABLE produtos (
                          id_produto INT AUTO_INCREMENT PRIMARY KEY,
                          nome VARCHAR(120) NOT NULL,
                          codigo_barras VARCHAR(13) NOT NULL UNIQUE,
                          preco DECIMAL(10, 2) NOT NULL,
                          quantidade_estoque DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
                          estoque_minimo DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
                          data_validade DATE NULL,
                          foto_url VARCHAR(255) NULL,
                          id_categoria INT NOT NULL,
                          id_unidade_medida INT NOT NULL,
                          CONSTRAINT fk_produtos_categoria
                              FOREIGN KEY (id_categoria) REFERENCES categorias (id_categoria),
                          CONSTRAINT fk_produtos_unidade_medida
                              FOREIGN KEY (id_unidade_medida) REFERENCES unidade_medida (id_unidade_medida)
);

CREATE TABLE movimentacoes (
                               movimentacao_id INT AUTO_INCREMENT PRIMARY KEY,
                               tipo ENUM('ENTRADA', 'SAIDA') NOT NULL,
                               quantidade DECIMAL(10, 2) NOT NULL,
                               data_hora DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                               motivo VARCHAR(255) NULL,
                               id_usuario INT NOT NULL,
                               id_produto INT NOT NULL,
                               CONSTRAINT fk_movimentacoes_usuario
                                   FOREIGN KEY (id_usuario) REFERENCES usuario (id_usuario),
                               CONSTRAINT fk_movimentacoes_produto
                                   FOREIGN KEY (id_produto) REFERENCES produtos (id_produto)
);