package com.ecommerce.ecommerce.service.carrinho;
import com.ecommerce.ecommerce.dto.carrinho.AdicionarItemCarrinhoDTO;
import com.ecommerce.ecommerce.dto.carrinho.CarrinhoResponseDTO;
import com.ecommerce.ecommerce.dto.carrinho.ItemCarrinhoDTO;
import com.ecommerce.ecommerce.entity.carrinho.Carrinho;
import com.ecommerce.ecommerce.entity.carrinho.CarrinhoItem;
import com.ecommerce.ecommerce.entity.produto.Produto;
import com.ecommerce.ecommerce.entity.produto.ProdutoVariacao;
import com.ecommerce.ecommerce.entity.usuario.Usuario;
import com.ecommerce.ecommerce.repository.carrinho.CarrinhoItemRepository;
import com.ecommerce.ecommerce.repository.carrinho.CarrinhoRepository;
import com.ecommerce.ecommerce.repository.produto.ProdutoVariacaoRepository;
import com.ecommerce.ecommerce.repository.usuario.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;


@Service
public class CarrinhoService {

    private final CarrinhoRepository carrinhoRepository;
    private final CarrinhoItemRepository carrinhoItemRepository;
    private final ProdutoVariacaoRepository produtoVariacaoRepository;
    private final UsuarioRepository usuarioRepository;

    public CarrinhoService(
            CarrinhoRepository carrinhoRepository,
            CarrinhoItemRepository carrinhoItemRepository,
            ProdutoVariacaoRepository produtoVariacaoRepository,
            UsuarioRepository usuarioRepository) {

        this.carrinhoRepository = carrinhoRepository;
        this.carrinhoItemRepository = carrinhoItemRepository;
        this.produtoVariacaoRepository = produtoVariacaoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // Busca o carrinho e converte para DTO
    @Transactional(readOnly = true)
    public CarrinhoResponseDTO buscarPorUsuario(Long usuarioId) {

        Carrinho carrinho = buscarCarrinhoEntidade(usuarioId);

        List<ItemCarrinhoDTO> itens = carrinhoItemRepository
                .findByCarrinhoId(carrinho.getId())
                .stream()
                .map(this::converterItemParaDTO)
                .toList();

        BigDecimal valorTotal = itens.stream()
                .map(ItemCarrinhoDTO::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new CarrinhoResponseDTO(
                carrinho.getId(),
                itens,
                valorTotal
        );
    }

    // Lista os itens do carrinho
    @Transactional(readOnly = true)
    public List<ItemCarrinhoDTO> listarItens(Long usuarioId) {

        Carrinho carrinho = buscarCarrinhoEntidade(usuarioId);

        return carrinhoItemRepository.findByCarrinhoId(carrinho.getId())
                .stream()
                .map(this::converterItemParaDTO)
                .toList();
    }

    // Adiciona um item ao carrinho
    @Transactional
    public ItemCarrinhoDTO adicionarItem(
            Long usuarioId,
            AdicionarItemCarrinhoDTO itemDTO) {

        if (itemDTO == null || itemDTO.produtoVariacaoId() == null) {
            throw new RuntimeException("Informe a variação do produto");
        }

        Integer quantidade = itemDTO.quantidade();

        if (quantidade == null || quantidade <= 0) {
            throw new RuntimeException("A quantidade deve ser maior que zero");
        }

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        ProdutoVariacao variacao = produtoVariacaoRepository
                .findById(itemDTO.produtoVariacaoId())
                .orElseThrow(() -> new RuntimeException("Variação do produto não encontrada"));

        if (variacao.getQuantidade() < quantidade) {
            throw new RuntimeException("Estoque insuficiente");
        }

        Carrinho carrinho = carrinhoRepository.findByUsuarioId(usuarioId)
                .orElseGet(() -> carrinhoRepository.save(new Carrinho(usuario)));

        CarrinhoItem item = carrinhoItemRepository
                .findByCarrinhoIdAndProdutoVariacaoId(
                        carrinho.getId(),
                        itemDTO.produtoVariacaoId()
                )
                .orElse(null);

        if (item != null) {

            int novaQuantidade = item.getQuantidade() + quantidade;

            if (novaQuantidade > variacao.getQuantidade()) {
                throw new RuntimeException("Estoque insuficiente");
            }

            item.setQuantidade(novaQuantidade);

        } else {

            item = new CarrinhoItem(carrinho, variacao, quantidade);
        }

        CarrinhoItem itemSalvo = carrinhoItemRepository.save(item);

        return converterItemParaDTO(itemSalvo);
    }

    // Atualiza a quantidade de um item
    @Transactional
    public ItemCarrinhoDTO atualizarQuantidade(
            Long usuarioId,
            Long produtoVariacaoId,
            Integer quantidade) {

        if (quantidade == null || quantidade <= 0) {
            throw new RuntimeException("A quantidade deve ser maior que zero");
        }

        Carrinho carrinho = buscarCarrinhoEntidade(usuarioId);

        CarrinhoItem item = carrinhoItemRepository
                .findByCarrinhoIdAndProdutoVariacaoId(
                        carrinho.getId(),
                        produtoVariacaoId
                )
                .orElseThrow(() -> new RuntimeException("Item não encontrado no carrinho"));

        ProdutoVariacao variacao = item.getProdutoVariacao();

        if (quantidade > variacao.getQuantidade()) {
            throw new RuntimeException("Estoque insuficiente");
        }

        item.setQuantidade(quantidade);

        CarrinhoItem itemSalvo = carrinhoItemRepository.save(item);

        return converterItemParaDTO(itemSalvo);
    }

    // Remove um item específico do carrinho
    @Transactional
    public void removerItem(Long usuarioId, Long produtoVariacaoId) {

        Carrinho carrinho = buscarCarrinhoEntidade(usuarioId);

        CarrinhoItem item = carrinhoItemRepository
                .findByCarrinhoIdAndProdutoVariacaoId(
                        carrinho.getId(),
                        produtoVariacaoId
                )
                .orElseThrow(() -> new RuntimeException("Item não encontrado no carrinho"));

        carrinhoItemRepository.delete(item);
    }

    // Remove todos os itens do carrinho
    @Transactional
    public void limparCarrinho(Long usuarioId) {

        Carrinho carrinho = buscarCarrinhoEntidade(usuarioId);

        carrinhoItemRepository.deleteByCarrinhoId(carrinho.getId());
    }

    // Busca a entidade do carrinho
    private Carrinho buscarCarrinhoEntidade(Long usuarioId) {

        return carrinhoRepository.findByUsuarioId(usuarioId)
                .orElseThrow(() -> new RuntimeException("Carrinho não encontrado"));
    }

    // Converte um item da entidade para DTO
    private ItemCarrinhoDTO converterItemParaDTO(CarrinhoItem item) {

        ProdutoVariacao variacao = item.getProdutoVariacao();
        Produto produto = variacao.getProduto();

        BigDecimal precoUnitario = produto.getPreco();

        BigDecimal subtotal = precoUnitario.multiply(
                BigDecimal.valueOf(item.getQuantidade())
        );

        return new ItemCarrinhoDTO(
                variacao.getId(),
                produto.getNome(),
                variacao.getTamanho(),
                precoUnitario,
                item.getQuantidade(),
                subtotal
        );
    }
}