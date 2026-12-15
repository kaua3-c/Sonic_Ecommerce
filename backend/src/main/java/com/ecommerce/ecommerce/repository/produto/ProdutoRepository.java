package com.ecommerce.ecommerce.repository.produto;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ecommerce.ecommerce.entity.produto.Produto;
public interface ProdutoRepository extends JpaRepository <Produto, Long> {
}
