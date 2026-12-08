CREATE TABLE situacao_produto (
                                  id_situacao_produto INT AUTO_INCREMENT PRIMARY KEY,
                                  nome VARCHAR(30) NOT NULL UNIQUE
);

INSERT INTO situacao_produto (id_situacao_produto, nome) VALUES
                                                             (1, 'ATIVO'),
                                                             (2, 'INATIVO');

ALTER TABLE produtos
    ADD COLUMN id_situacao_produto INT NOT NULL DEFAULT 1,
    ADD CONSTRAINT fk_produtos_situacao_produto
        FOREIGN KEY (id_situacao_produto) REFERENCES situacao_produto (id_situacao_produto);