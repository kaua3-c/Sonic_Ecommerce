package com.ecommerce.ecommerce.dto.carrinho;

import java.math.BigDecimal;

public record ItemCarrinhoDTO(
        Long produtoVariacaoId,
        String nomeProduto,
        String tamanho,
        BigDecimal precoUnitario,
        Integer quantidade,
        BigDecimal subtotal

){}
