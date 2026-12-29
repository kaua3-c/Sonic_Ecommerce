
CREATE TABLE tokens_redefinicao_senha (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    usuario_id BIGINT NOT NULL,

    token_hash VARCHAR(64) NOT NULL UNIQUE,

    data_expiracao TIMESTAMP WITH TIME ZONE NOT NULL,

    utilizado BOOLEAN NOT NULL DEFAULT FALSE,

    criado_em TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_token_redefinicao_usuario
        FOREIGN KEY (usuario_id)
        REFERENCES usuarios(id)
        ON DELETE CASCADE
);

CREATE INDEX idx_tokens_redefinicao_usuario
    ON tokens_redefinicao_senha(usuario_id);

CREATE INDEX idx_tokens_redefinicao_expiracao
    ON tokens_redefinicao_senha(data_expiracao);
