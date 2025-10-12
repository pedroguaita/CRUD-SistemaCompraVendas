DROP DATABASE IF EXISTS bd_compras_vendas;
CREATE DATABASE bd_compras_vendas;
USE bd_compras_vendas;

CREATE TABLE cliente (
    cli_codigo INT PRIMARY KEY,
    cli_nome VARCHAR(120),
    cli_rua VARCHAR(120),
    cli_numero INT,
    cli_bairro VARCHAR(120),
    cli_cidade VARCHAR(120),
    cli_estado VARCHAR(2),
    cli_cep VARCHAR(10),
    cli_email VARCHAR(120),
    cli_telefone VARCHAR(30)
);

CREATE TABLE fornecedor (
    for_codigo INT PRIMARY KEY,
    for_nome VARCHAR(120),
    for_nome_fant VARCHAR(120),
    for_cnpj VARCHAR(20),
    for_rua VARCHAR(120),
    for_numero INT,
    for_bairro VARCHAR(120),
    for_cidade VARCHAR(120),
    for_estado VARCHAR(2),
    for_cep VARCHAR(10),
    for_email VARCHAR(120),
    for_telefone VARCHAR(30)
);

CREATE TABLE produto (
    pro_codigo INT PRIMARY KEY,
    pro_nome VARCHAR(120),
    pro_descricao VARCHAR(250),
    pro_preco_venda FLOAT,
    pro_qtd_estoque INT
);

CREATE TABLE nota (
    nota_codigo INT PRIMARY KEY,
    nota_tipo VARCHAR(10),
    cli_codigo INT,
    for_codigo INT,
    data_emissao DATE,
    FOREIGN KEY (cli_codigo) REFERENCES cliente(cli_codigo),
    FOREIGN KEY (for_codigo) REFERENCES fornecedor(for_codigo)
);

CREATE TABLE nota_item (
    nota_codigo INT,
    item_numero INT,
    pro_codigo INT,
    quantidade INT,
    preco_item FLOAT,
    PRIMARY KEY (nota_codigo, item_numero),
    FOREIGN KEY (nota_codigo) REFERENCES nota(nota_codigo),
    FOREIGN KEY (pro_codigo) REFERENCES produto(pro_codigo)
);


-- Cliente
INSERT INTO cliente (
  cli_codigo, cli_nome, cli_rua, cli_numero, cli_bairro, cli_cidade, cli_estado, cli_cep, cli_email, cli_telefone
) VALUES (
  1, 'João da Silva', 'Rua A', 123, 'Centro', 'São Paulo', 'SP', '01000-000', 'joao@example.com', '11-99999-0001'
);

-- Fornecedor
INSERT INTO fornecedor (
  for_codigo, for_nome, for_nome_fant, for_cnpj, for_rua, for_numero, for_bairro, for_cidade, for_estado, for_cep, for_email, for_telefone
) VALUES (
  1, 'Comercial ABC Ltda', 'ABC', '12.345.678/0001-99', 'Av. Industrial', 1000, 'Distrito', 'São Paulo', 'SP', '02000-000', 'contato@abc.com.br', '11-3333-4455'
);

-- Produto
INSERT INTO produto (
  pro_codigo, pro_nome, pro_descricao, pro_preco_venda, pro_qtd_estoque
) VALUES (
  1, 'Arroz 5kg', 'Arroz branco tipo 1', 25.90, 100
);


INSERT INTO nota (nota_codigo, nota_tipo, cli_codigo, for_codigo, data_emissao)
VALUES (100, 'SAIDA', 1, NULL, '2025-10-12');

INSERT INTO nota_item (nota_codigo, item_numero, pro_codigo, quantidade, preco_item)
VALUES (100, 1, 1, 2, 25.90);  


INSERT INTO nota (nota_codigo, nota_tipo, cli_codigo, for_codigo, data_emissao)
VALUES (101, 'ENTRADA', NULL, 1, '2025-10-12');

INSERT INTO nota_item (nota_codigo, item_numero, pro_codigo, quantidade, preco_item)
VALUES (101, 1, 1, 50, 23.00); 

