package com.ecommerce.ecommerce.repository.pedido;

import com.ecommerce.ecommerce.entity.pedido.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository <Pedido, Long> {
}
