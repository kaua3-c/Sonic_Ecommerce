package com.ecommerce.ecommerce.repository.carrinho;

import com.ecommerce.ecommerce.entity.carrinho.CarrinhoItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CarrinhoItemRepository extends JpaRepository <CarrinhoItem, Long> {

    Optional<CarrinhoItem> findByCarrinhoIdAndProdutoVariacaoId(
            Long carrinhoId,
            Long produtoVariacaoId
    );

    List<CarrinhoItem> findByCarrinhoId(Long carrinhoId);

    void deleteByCarrinhoId(Long carrinhoId);

}
