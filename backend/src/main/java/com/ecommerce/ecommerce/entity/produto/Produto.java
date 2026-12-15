package com.ecommerce.ecommerce.entity.produto;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
@Entity
@Table(name = "produtos")
@Getter
@Setter
public class Produto    {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, length = 150)
private String nome;
    @Column(columnDefinition = "TEXT")
private String descricao;
    @Column(nullable = false, precision = 10, scale = 2)
private BigDecimal preco;
    @Column(length = 500)
private String imagem;

    public Produto(){}
    public Produto( String nome, String descricao, BigDecimal preco, String imagem) {

        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.imagem = imagem;
    }
}
