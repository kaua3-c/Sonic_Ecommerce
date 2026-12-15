package com.ecommerce.ecommerce.repository.pedido;

import com.ecommerce.ecommerce.entity.pedido.Pedido;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PedidoRepository extends JpaRepository <Pedido, Long> {
    Optional<Pedido> findByUsuarioId(Long usuarioId);

    List<Pedido> findAllByUsuarioId(Long usuarioId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT p FROM Pedido p WHERE p.id = :id")
    Optional<Pedido> buscarPorIdComBloqueio(@Param("id") Long id);
}
