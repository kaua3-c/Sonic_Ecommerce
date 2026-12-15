package com.ecommerce.ecommerce.dto.pedido;

import java.math.BigDecimal;

public record PedidoItemDTO(
        Long produtoVariacaoId,
        String nomeProduto,
        String tamanho,
        Integer quantidade,
        BigDecimal precoUnitario,
        BigDecimal subtotal
) {}
