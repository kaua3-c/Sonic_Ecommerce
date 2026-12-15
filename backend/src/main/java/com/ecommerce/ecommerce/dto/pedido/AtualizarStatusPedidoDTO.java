package com.ecommerce.ecommerce.dto.pedido;

import com.ecommerce.ecommerce.enums.StatusPedido;
import jakarta.validation.constraints.NotNull;

public record AtualizarStatusPedidoDTO(

        @NotNull(message = "O status é obrigatório")
        StatusPedido status

) {}
