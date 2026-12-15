package com.ecommerce.ecommerce.dto.carrinho;

import java.math.BigDecimal;
import java.util.List;

public record CarrinhoResponseDTO(
        Long id,
        List<ItemCarrinhoDTO> itens,
        BigDecimal valorTotal
){}
