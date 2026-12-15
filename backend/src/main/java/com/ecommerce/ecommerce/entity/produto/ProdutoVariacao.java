package com.ecommerce.ecommerce.entity.produto;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

@Entity
@Table(
        name = "produto_variacoes",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_produto_tamanho",
                        columnNames = {"produto_id", "tamanho"}
                )
        }
)
public class ProdutoVariacao {
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;

    @Column(nullable = false, length = 10)
    private String tamanho;

    @Column(nullable = false)
    private Integer quantidade = 0;

    public ProdutoVariacao() {
    }

    public ProdutoVariacao(Produto produto, String tamanho, Integer quantidade) {
        this.produto = produto;
        this.tamanho = tamanho;
        this.quantidade = quantidade;
    }


}
