package com.ecommerce.ecommerce.entity.pedido;

import com.ecommerce.ecommerce.entity.usuario.Usuario;
import com.ecommerce.ecommerce.enums.StatusPedido;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Getter
@Setter
@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Column(name = "data_pedido", updatable = false)
    private LocalDateTime dataPedido;

    @Column(name = "valor_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorTotal;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatusPedido status = StatusPedido.PENDENTE;

    public Pedido() {
    }

    public Pedido(Usuario usuario, BigDecimal valorTotal) {
        this.usuario = usuario;
        this.valorTotal = valorTotal;
    }

    @PrePersist
    protected void prePersist() {
        if (dataPedido == null) {
            dataPedido = LocalDateTime.now();
        }

        if (valorTotal == null) {
            valorTotal = BigDecimal.ZERO;
        }

        if (status == null) {
            status = StatusPedido.PENDENTE;
        }
    }
}

