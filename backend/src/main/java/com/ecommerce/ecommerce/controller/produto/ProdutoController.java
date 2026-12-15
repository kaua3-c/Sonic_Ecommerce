package com.ecommerce.ecommerce.controller.produto;

import com.ecommerce.ecommerce.dto.produto.ProdutoRequestDTO;
import com.ecommerce.ecommerce.dto.produto.ProdutoResponseDTO;
import com.ecommerce.ecommerce.service.produto.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    // Lista todos os produtos
    @GetMapping
    public ResponseEntity<List<ProdutoResponseDTO>> listarTodos() {

        return ResponseEntity.ok(produtoService.listarTodos());
    }

    // Busca um produto pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(produtoService.buscarPorId(id));
    }

    // Cadastra um novo produto
    @PostMapping
    public ResponseEntity<ProdutoResponseDTO> cadastrar(
            @Valid @RequestBody ProdutoRequestDTO produtoDTO) {

        ProdutoResponseDTO produtoSalvo = produtoService.cadastrar(produtoDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(produtoSalvo);
    }

    // Atualiza um produto existente
    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProdutoRequestDTO produtoDTO) {

        return ResponseEntity.ok(produtoService.atualizar(id, produtoDTO));
    }

    // Exclui um produto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        produtoService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}