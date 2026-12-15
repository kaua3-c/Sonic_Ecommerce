package com.ecommerce.ecommerce.dto.pedido;

import com.ecommerce.ecommerce.enums.StatusPedido;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponseDTO(
        Long id,
        LocalDateTime dataPedido,
        BigDecimal valorTotal,
        StatusPedido status,
        List<PedidoItemDTO> itens
) {}