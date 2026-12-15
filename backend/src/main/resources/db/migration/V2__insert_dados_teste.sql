
-- ==========================================
-- USUARIOS
-- ==========================================

INSERT INTO usuarios (nome, email, senha) VALUES
('Lucas Mendes', 'lucas@email.com', '$2a$10$abcdefghijklmnopqrstuv'),
('Mariana Costa', 'mariana@email.com', '$2a$10$abcdefghijklmnopqrstuv'),
('Pedro Oliveira', 'pedro@email.com', '$2a$10$abcdefghijklmnopqrstuv'),
('Ana Souza', 'ana@email.com', '$2a$10$abcdefghijklmnopqrstuv'),
('Gabriel Santos', 'gabriel@email.com', '$2a$10$abcdefghijklmnopqrstuv');


-- ==========================================
-- PRODUTOS
-- ==========================================

INSERT INTO produtos (nome, descricao, preco, imagem) VALUES
('Camiseta Básica Preta', 'Camiseta básica de algodão preta.', 59.90, 'https://placehold.co/600x600?text=Camiseta+Preta'),
('Camiseta Oversized Branca', 'Camiseta oversized de algodão branca.', 89.90, 'https://placehold.co/600x600?text=Camiseta+Branca'),
('Calça Jeans Slim', 'Calça jeans masculina com modelagem slim.', 159.90, 'https://placehold.co/600x600?text=Calca+Jeans'),
('Moletom Cinza', 'Moletom confortável na cor cinza.', 189.90, 'https://placehold.co/600x600?text=Moletom'),
('Jaqueta Corta-Vento', 'Jaqueta leve para dias mais frios.', 219.90, 'https://placehold.co/600x600?text=Jaqueta');


-- ==========================================
-- PRODUTO_VARIACOES
-- ==========================================

INSERT INTO produto_variacoes (produto_id, tamanho, quantidade) VALUES
(1, 'P', 10),
(1, 'M', 15),
(1, 'G', 8),
(2, 'M', 12),
(2, 'G', 10),
(3, '40', 5),
(3, '42', 8),
(4, 'M', 7),
(4, 'G', 9),
(5, 'G', 6);


-- ==========================================
-- CARRINHOS
-- ==========================================

INSERT INTO carrinhos (usuario_id, data_criacao) VALUES
(1, CURRENT_TIMESTAMP),
(2, CURRENT_TIMESTAMP),
(3, CURRENT_TIMESTAMP),
(4, CURRENT_TIMESTAMP),
(5, CURRENT_TIMESTAMP);


-- ==========================================
-- CARRINHO_ITENS
-- ==========================================

INSERT INTO carrinho_itens (carrinho_id, produto_variacao_id, quantidade) VALUES
(1, 1, 2),
(2, 4, 1),
(3, 6, 1),
(4, 8, 2),
(5, 10, 1);


-- ==========================================
-- PEDIDOS
-- ==========================================

INSERT INTO pedidos (usuario_id, data_pedido, valor_total, status) VALUES
(1, CURRENT_TIMESTAMP, 119.80, 'PENDENTE'),
(2, CURRENT_TIMESTAMP, 89.90, 'PAGO'),
(3, CURRENT_TIMESTAMP, 159.90, 'ENVIADO'),
(4, CURRENT_TIMESTAMP, 379.80, 'ENTREGUE'),
(5, CURRENT_TIMESTAMP, 219.90, 'CANCELADO');


-- ==========================================
-- PEDIDO_ITENS
-- ==========================================

INSERT INTO pedido_itens
(pedido_id, produto_variacao_id, nome_produto, tamanho, quantidade, preco_unitario)
VALUES
(1, 1, 'Camiseta Básica Preta', 'P', 2, 59.90),
(2, 4, 'Camiseta Oversized Branca', 'M', 1, 89.90),
(3, 6, 'Calça Jeans Slim', '40', 1, 159.90),
(4, 8, 'Moletom Cinza', 'M', 2, 189.90),
(5, 10, 'Jaqueta Corta-Vento', 'G', 1, 219.90);
