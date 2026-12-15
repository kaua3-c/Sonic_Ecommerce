package com.ecommerce.ecommerce.service.pedido;

import com.ecommerce.ecommerce.dto.pedido.PedidoItemDTO;
import com.ecommerce.ecommerce.dto.pedido.PedidoResponseDTO;
import com.ecommerce.ecommerce.dto.produto.ProdutoResponseDTO;
import com.ecommerce.ecommerce.entity.carrinho.Carrinho;
import com.ecommerce.ecommerce.entity.carrinho.CarrinhoItem;
import com.ecommerce.ecommerce.entity.pedido.Pedido;
import com.ecommerce.ecommerce.entity.pedido.PedidoItem;
import com.ecommerce.ecommerce.entity.produto.Produto;
import com.ecommerce.ecommerce.entity.produto.ProdutoVariacao;
import com.ecommerce.ecommerce.entity.usuario.Usuario;
import com.ecommerce.ecommerce.enums.StatusPedido;
import com.ecommerce.ecommerce.repository.carrinho.CarrinhoItemRepository;
import com.ecommerce.ecommerce.repository.carrinho.CarrinhoRepository;
import com.ecommerce.ecommerce.repository.pedido.PedidoItemRepository;
import com.ecommerce.ecommerce.repository.pedido.PedidoRepository;
import com.ecommerce.ecommerce.repository.produto.ProdutoVariacaoRepository;
import com.ecommerce.ecommerce.repository.usuario.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.math.BigDecimal;
import java.util.List;

    @Service
    public class PedidoService {

        private final PedidoRepository pedidoRepository;
        private final PedidoItemRepository pedidoItemRepository;
        private final CarrinhoRepository carrinhoRepository;
        private final CarrinhoItemRepository carrinhoItemRepository;
        private final UsuarioRepository usuarioRepository;
        private final ProdutoVariacaoRepository produtoVariacaoRepository;

        public PedidoService(
                PedidoRepository pedidoRepository,
                PedidoItemRepository pedidoItemRepository,
                CarrinhoRepository carrinhoRepository,
                CarrinhoItemRepository carrinhoItemRepository,
                UsuarioRepository usuarioRepository,
                ProdutoVariacaoRepository produtoVariacaoRepository) {

            this.pedidoRepository = pedidoRepository;
            this.pedidoItemRepository = pedidoItemRepository;
            this.carrinhoRepository = carrinhoRepository;
            this.carrinhoItemRepository = carrinhoItemRepository;
            this.usuarioRepository = usuarioRepository;
            this.produtoVariacaoRepository = produtoVariacaoRepository;
        }

        // Busca um pedido pelo ID
        @Transactional(readOnly = true)
        public PedidoResponseDTO buscarPorId(Long id) {

            Pedido pedido = pedidoRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

            return converterParaDTO(pedido);
        }

        // Lista os pedidos de um usuário
        @Transactional(readOnly = true)
        public List<PedidoResponseDTO> listarPorUsuario(Long usuarioId) {

            if (!usuarioRepository.existsById(usuarioId)) {
                throw new RuntimeException("Usuário não encontrado");
            }

            return pedidoRepository.findAllByUsuarioId(usuarioId)
                    .stream()
                    .map(this::converterParaDTO)
                    .toList();
        }

        // Cria um pedido a partir do carrinho
        @Transactional
        public PedidoResponseDTO criarPedido(Long usuarioId) {

            Usuario usuario = usuarioRepository.findById(usuarioId)
                    .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

            Carrinho carrinho = carrinhoRepository.buscarPorUsuarioComBloqueio(usuarioId)
                    .orElseThrow(() -> new RuntimeException("Carrinho não encontrado"));

            List<CarrinhoItem> itensCarrinho = carrinhoItemRepository
                    .findByCarrinhoId(carrinho.getId());

            itensCarrinho = itensCarrinho.stream()
                    .sorted(Comparator.comparing(
                            item -> item.getProdutoVariacao().getId()
                    ))
                    .toList();

            if (itensCarrinho.isEmpty()) {
                throw new RuntimeException("O carrinho está vazio");
            }

            Pedido pedido = new Pedido();
            pedido.setUsuario(usuario);
            pedido.setStatus(StatusPedido.PENDENTE);
            pedido.setValorTotal(BigDecimal.ZERO);

            BigDecimal valorTotal = BigDecimal.ZERO;

            Pedido pedidoSalvo = pedidoRepository.save(pedido);

            for (CarrinhoItem item : itensCarrinho) {

                ProdutoVariacao variacao = produtoVariacaoRepository
                        .buscarPorIdComBloqueio(item.getProdutoVariacao().getId())
                        .orElseThrow(() -> new RuntimeException(
                                "Variação do produto não encontrada"
                        ));

                if (variacao.getQuantidade() < item.getQuantidade()) {
                    throw new RuntimeException(
                            "Estoque insuficiente para o produto: "
                                    + variacao.getProduto().getNome()
                    );
                }

                BigDecimal precoUnitario = variacao.getProduto().getPreco();

                BigDecimal subtotal = precoUnitario.multiply(
                        BigDecimal.valueOf(item.getQuantidade())
                );

                valorTotal = valorTotal.add(subtotal);

                variacao.setQuantidade(
                        variacao.getQuantidade() - item.getQuantidade()
                );

                PedidoItem pedidoItem = new PedidoItem();
                pedidoItem.setPedido(pedidoSalvo);
                pedidoItem.setProdutoVariacao(variacao);
                pedidoItem.setNomeProduto(variacao.getProduto().getNome());
                pedidoItem.setTamanho(variacao.getTamanho());
                pedidoItem.setQuantidade(item.getQuantidade());
                pedidoItem.setPrecoUnitario(precoUnitario);

                pedidoItemRepository.save(pedidoItem);
            }

            pedidoSalvo.setValorTotal(valorTotal);

            carrinhoItemRepository.deleteByCarrinhoId(carrinho.getId());

            return converterParaDTO(pedidoSalvo);
        }

        // Cancela um pedido e devolve os produtos ao estoque
        @Transactional
        public PedidoResponseDTO cancelarPedido(Long pedidoId) {

            Pedido pedido = pedidoRepository.buscarPorIdComBloqueio(pedidoId)
                    .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

            if (pedido.getStatus() == StatusPedido.CANCELADO) {
                throw new RuntimeException("Este pedido já foi cancelado");
            }

            if (pedido.getStatus() == StatusPedido.ENVIADO ||
                    pedido.getStatus() == StatusPedido.ENTREGUE) {

                throw new RuntimeException(
                        "Não é possível cancelar um pedido enviado ou entregue"
                );
            }

            List<PedidoItem> itens = pedidoItemRepository.findByPedidoId(pedidoId);

            List<PedidoItem> itensOrdenados = itens.stream()
                    .filter(item -> item.getProdutoVariacao() != null)
                    .sorted(Comparator.comparing(
                            item -> item.getProdutoVariacao().getId()
                    ))
                    .toList();

            for (PedidoItem item : itensOrdenados) {

                ProdutoVariacao variacao = produtoVariacaoRepository
                        .buscarPorIdComBloqueio(item.getProdutoVariacao().getId())
                        .orElse(null);

                if (variacao != null) {
                    variacao.setQuantidade(
                            variacao.getQuantidade() + item.getQuantidade()
                    );
                }
            }

            pedido.setStatus(StatusPedido.CANCELADO);

            Pedido pedidoSalvo = pedidoRepository.save(pedido);

            return converterParaDTO(pedidoSalvo);
        }

        // Atualiza o status de um pedido
        @Transactional
        public PedidoResponseDTO atualizarStatus(Long pedidoId, StatusPedido novoStatus) {

            if (novoStatus == null) {
                throw new RuntimeException("O status é obrigatório");
            }

            if (novoStatus == StatusPedido.CANCELADO) {
                return cancelarPedido(pedidoId);
            }

            Pedido pedido = pedidoRepository.buscarPorIdComBloqueio(pedidoId)
                    .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

            StatusPedido statusAtual = pedido.getStatus();

            boolean transicaoPermitida = switch (statusAtual) {
                case PENDENTE -> novoStatus == StatusPedido.PAGO;
                case PAGO -> novoStatus == StatusPedido.ENVIADO;
                case ENVIADO -> novoStatus == StatusPedido.ENTREGUE;
                case ENTREGUE, CANCELADO -> false;
            };

            if (!transicaoPermitida) {
                throw new RuntimeException(
                        "Não é possível alterar o pedido de "
                                + statusAtual + " para " + novoStatus
                );
            }

            pedido.setStatus(novoStatus);

            Pedido pedidoSalvo = pedidoRepository.save(pedido);

            return converterParaDTO(pedidoSalvo);
        }

        // Converte um pedido para DTO
        private PedidoResponseDTO converterParaDTO(Pedido pedido) {

            List<PedidoItemDTO> itens = pedidoItemRepository
                    .findByPedidoId(pedido.getId())
                    .stream()
                    .map(this::converterItemParaDTO)
                    .toList();

            return new PedidoResponseDTO(
                    pedido.getId(),
                    pedido.getDataPedido(),
                    pedido.getValorTotal(),
                    pedido.getStatus(),
                    itens
            );
        }

        // Converte um item do pedido para DTO
        private PedidoItemDTO converterItemParaDTO(PedidoItem item) {

            Long produtoVariacaoId = item.getProdutoVariacao() != null
                    ? item.getProdutoVariacao().getId()
                    : null;

            BigDecimal subtotal = item.getPrecoUnitario().multiply(
                    BigDecimal.valueOf(item.getQuantidade())
            );

            return new PedidoItemDTO(
                    produtoVariacaoId,
                    item.getNomeProduto(),
                    item.getTamanho(),
                    item.getQuantidade(),
                    item.getPrecoUnitario(),
                    subtotal
            );
        }
    }