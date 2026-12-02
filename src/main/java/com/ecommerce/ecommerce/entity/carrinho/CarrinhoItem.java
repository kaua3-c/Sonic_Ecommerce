package com.ecommerce.ecommerce.entity.carrinho;
import com.ecommerce.ecommerce.enums.StatusPedido;
import com.ecommerce.ecommerce.entity.produto.ProdutoVariacao;
import jakarta.persistence.*;

@Entity
@Table(
        name = "carrinho_itens",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_carrinho_variacao",
                        columnNames = {"carrinho_id", "produto_variacao_id"}
                )
        }
)
public class CarrinhoItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "carrinho_id", nullable = false)
    private Carrinho carrinho;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_variacao_id", nullable = false)
    private ProdutoVariacao produtoVariacao;

    @Column(nullable = false)
    private Integer quantidade = 1;

    public CarrinhoItem() {
    }

    public CarrinhoItem(Carrinho carrinho, ProdutoVariacao produtoVariacao, Integer quantidade) {
        this.carrinho = carrinho;
        this.produtoVariacao = produtoVariacao;
        this.quantidade = quantidade;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Carrinho getCarrinho() {
        return carrinho;
    }

    public void setCarrinho(Carrinho carrinho) {
        this.carrinho = carrinho;
    }

    public ProdutoVariacao getProdutoVariacao() {
        return produtoVariacao;
    }

    public void setProdutoVariacao(ProdutoVariacao produtoVariacao) {
        this.produtoVariacao = produtoVariacao;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}