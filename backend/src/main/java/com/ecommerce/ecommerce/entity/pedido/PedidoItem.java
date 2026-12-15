package com.ecommerce.ecommerce.entity.pedido;

import com.ecommerce.ecommerce.entity.produto.ProdutoVariacao;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "pedido_itens")
public class PedidoItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_variacao_id")
    private ProdutoVariacao produtoVariacao;

    @Column(name = "nome_produto", nullable = false, length = 150)
    private String nomeProduto;

    @Column(nullable = false, length = 10)
    private String tamanho;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(name = "preco_unitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal precoUnitario;

    public PedidoItem() {
    }

    public PedidoItem(
            Pedido pedido,
            ProdutoVariacao produtoVariacao,
            String nomeProduto,
            String tamanho,
            Integer quantidade,
            BigDecimal precoUnitario
    ) {
        this.pedido = pedido;
        this.produtoVariacao = produtoVariacao;
        this.nomeProduto = nomeProduto;
        this.tamanho = tamanho;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }


}