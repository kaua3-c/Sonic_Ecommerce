package com.ecommerce.ecommerce.repository.pedido;

import com.ecommerce.ecommerce.entity.pedido.PedidoItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoItemRepository extends JpaRepository <PedidoItem, Long> {
    List<PedidoItem> findByPedidoId(Long pedidoId);
}
