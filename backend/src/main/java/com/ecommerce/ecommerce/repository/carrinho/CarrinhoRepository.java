package com.ecommerce.ecommerce.repository.carrinho;

import com.ecommerce.ecommerce.entity.carrinho.Carrinho;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CarrinhoRepository extends JpaRepository <Carrinho, Long> {
    Optional<Carrinho> findByUsuarioId(Long usuarioId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT c FROM Carrinho c WHERE c.usuario.id = :usuarioId")
    Optional<Carrinho> buscarPorUsuarioComBloqueio(@Param("usuarioId") Long usuarioId);
}
