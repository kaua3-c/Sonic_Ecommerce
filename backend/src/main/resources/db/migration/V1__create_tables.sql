CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS produtos (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    descricao TEXT,
    preco DECIMAL(10,2) NOT NULL CHECK (preco >= 0),
    imagem VARCHAR(500)
);

CREATE TABLE IF NOT EXISTS produto_variacoes (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    produto_id BIGINT NOT NULL,
    tamanho VARCHAR(10) NOT NULL,
    quantidade INT NOT NULL DEFAULT 0 CHECK (quantidade >= 0),

    CONSTRAINT fk_variacao_produto
        FOREIGN KEY (produto_id) REFERENCES produtos(id),

    CONSTRAINT uk_produto_tamanho
        UNIQUE (produto_id, tamanho)
);

CREATE TABLE IF NOT EXISTS carrinhos (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    usuario_id BIGINT NOT NULL UNIQUE,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_carrinho_usuario
        FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
);

CREATE TABLE IF NOT EXISTS carrinho_itens (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    carrinho_id BIGINT NOT NULL,
    produto_variacao_id BIGINT NOT NULL,
    quantidade INT NOT NULL DEFAULT 1 CHECK (quantidade > 0),

    CONSTRAINT fk_item_carrinho
        FOREIGN KEY (carrinho_id) REFERENCES carrinhos(id),

    CONSTRAINT fk_item_variacao
        FOREIGN KEY (produto_variacao_id) REFERENCES produto_variacoes(id),

    CONSTRAINT uk_carrinho_variacao
        UNIQUE (carrinho_id, produto_variacao_id)
);

CREATE TABLE IF NOT EXISTS pedidos (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    usuario_id BIGINT NOT NULL,
    data_pedido TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    valor_total DECIMAL(10,2) NOT NULL CHECK (valor_total >= 0),
    status VARCHAR(30) NOT NULL DEFAULT 'PENDENTE',

    CONSTRAINT fk_pedido_usuario
        FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
);

CREATE TABLE IF NOT EXISTS pedido_itens (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    pedido_id BIGINT NOT NULL,
    produto_variacao_id BIGINT,
    nome_produto VARCHAR(150) NOT NULL,
    tamanho VARCHAR(10) NOT NULL,
    quantidade INT NOT NULL CHECK (quantidade > 0),
    preco_unitario DECIMAL(10,2) NOT NULL CHECK (preco_unitario >= 0),

    CONSTRAINT fk_item_pedido
        FOREIGN KEY (pedido_id) REFERENCES pedidos(id),

    CONSTRAINT fk_pedido_item_variacao
        FOREIGN KEY (produto_variacao_id)
        REFERENCES produto_variacoes(id)
        ON DELETE SET NULL
);