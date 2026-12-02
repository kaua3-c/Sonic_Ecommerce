package com.ecommerce.ecommerce.repository.carrinho;

import com.ecommerce.ecommerce.entity.carrinho.Carrinho;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarrinhoRepository extends JpaRepository <Carrinho, Long> {
}
