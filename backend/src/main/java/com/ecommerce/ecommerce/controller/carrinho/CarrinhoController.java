package com.ecommerce.ecommerce.controller.carrinho;

import com.ecommerce.ecommerce.dto.carrinho.AdicionarItemCarrinhoDTO;
import com.ecommerce.ecommerce.dto.carrinho.CarrinhoResponseDTO;
import com.ecommerce.ecommerce.dto.carrinho.ItemCarrinhoDTO;
import com.ecommerce.ecommerce.service.carrinho.CarrinhoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carrinhos")
public class CarrinhoController {

    private final CarrinhoService carrinhoService;

    public CarrinhoController(CarrinhoService carrinhoService) {
        this.carrinhoService = carrinhoService;
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<CarrinhoResponseDTO> buscarPorUsuario(
            @PathVariable Long usuarioId) {

        return ResponseEntity.ok(carrinhoService.buscarPorUsuario(usuarioId));
    }

    @GetMapping("/usuario/{usuarioId}/itens")
    public ResponseEntity<List<ItemCarrinhoDTO>> listarItens(
            @PathVariable Long usuarioId) {

        return ResponseEntity.ok(carrinhoService.listarItens(usuarioId));
    }

    @PostMapping("/usuario/{usuarioId}/itens")
    public ResponseEntity<ItemCarrinhoDTO> adicionarItem(
            @PathVariable Long usuarioId,
            @Valid @RequestBody AdicionarItemCarrinhoDTO itemDTO) {

        ItemCarrinhoDTO itemAdicionado =
                carrinhoService.adicionarItem(usuarioId, itemDTO);

        return ResponseEntity.ok(itemAdicionado);
    }

    @PutMapping("/usuario/{usuarioId}/itens/{produtoVariacaoId}")
    public ResponseEntity<ItemCarrinhoDTO> atualizarQuantidade(
            @PathVariable Long usuarioId,
            @PathVariable Long produtoVariacaoId,
            @RequestParam Integer quantidade) {

        return ResponseEntity.ok(
                carrinhoService.atualizarQuantidade(
                        usuarioId, produtoVariacaoId, quantidade
                )
        );
    }

    @DeleteMapping("/usuario/{usuarioId}/itens/{produtoVariacaoId}")
    public ResponseEntity<Void> removerItem(
            @PathVariable Long usuarioId,
            @PathVariable Long produtoVariacaoId) {

        carrinhoService.removerItem(usuarioId, produtoVariacaoId);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/usuario/{usuarioId}/itens")
    public ResponseEntity<Void> limparCarrinho(
            @PathVariable Long usuarioId) {

        carrinhoService.limparCarrinho(usuarioId);

        return ResponseEntity.noContent().build();
    }
}