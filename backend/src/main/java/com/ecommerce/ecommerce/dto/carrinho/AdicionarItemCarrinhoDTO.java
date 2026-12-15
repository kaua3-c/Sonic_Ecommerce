package com.ecommerce.ecommerce.dto.carrinho;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AdicionarItemCarrinhoDTO(

        @NotNull(message = "O ID da variação é obrigatório")
        Long produtoVariacaoId,

        @NotNull(message = "A quantidade é obrigatória")
        @Positive(message = "A quantidade deve ser maior que zero")
        Integer quantidade

) {}