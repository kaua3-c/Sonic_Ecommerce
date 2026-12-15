package com.ecommerce.ecommerce.service.produto;

import com.ecommerce.ecommerce.dto.produto.ProdutoRequestDTO;
import com.ecommerce.ecommerce.dto.produto.ProdutoResponseDTO;
import com.ecommerce.ecommerce.entity.produto.Produto;
import com.ecommerce.ecommerce.repository.produto.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;


    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    private ProdutoResponseDTO converterParaDTO(Produto produto) {

        return new ProdutoResponseDTO(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getPreco(),
                produto.getImagem()
        );
    }


    public List<ProdutoResponseDTO> listarTodos() {

        return produtoRepository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public ProdutoResponseDTO buscarPorId(Long id) {

        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        return converterParaDTO(produto);
    }

    public ProdutoResponseDTO cadastrar(ProdutoRequestDTO produtoDTO) {
        Produto produto = new Produto();

        produto.setNome(produtoDTO.nome());
        produto.setDescricao(produtoDTO.descricao());
        produto.setPreco(produtoDTO.preco());
        produto.setImagem(produtoDTO.imagem());

        Produto produtoSalvo = produtoRepository.save(produto);

        return converterParaDTO(produtoSalvo);
    }
    //prod
    public ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO produtoAtualizado) {

        Produto produtoExistente = produtoRepository.findById(id)
                        .orElseThrow(()-> new RuntimeException("Produto não encontrado"));

        produtoExistente.setNome(produtoAtualizado.nome());
        produtoExistente.setDescricao(produtoAtualizado.descricao());
        produtoExistente.setPreco(produtoAtualizado.preco());
        produtoExistente.setImagem(produtoAtualizado.imagem());

        Produto produtoSalvo = produtoRepository.save(produtoExistente);

        return converterParaDTO(produtoSalvo);
    }

    // Excluir produto
    public void excluir(Long id) {
        Produto produtoExistente = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto nao econtrado"));

        produtoRepository.delete(produtoExistente);
    }
}