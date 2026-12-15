package com.ecommerce.ecommerce.controller.pedido;



import com.ecommerce.ecommerce.dto.pedido.AtualizarStatusPedidoDTO;
import com.ecommerce.ecommerce.dto.pedido.PedidoResponseDTO;
import com.ecommerce.ecommerce.service.pedido.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping("/usuario/{usuarioId}")
    public ResponseEntity<PedidoResponseDTO> criarPedido(
            @PathVariable Long usuarioId) {

        PedidoResponseDTO pedido = pedidoService.criarPedido(usuarioId);

        return ResponseEntity.status(HttpStatus.CREATED).body(pedido);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<PedidoResponseDTO>> listarPorUsuario(
            @PathVariable Long usuarioId) {

        return ResponseEntity.ok(pedidoService.listarPorUsuario(usuarioId));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<PedidoResponseDTO> atualizarStatus(
            @PathVariable Long id,
            @Valid @RequestBody AtualizarStatusPedidoDTO statusDTO) {

        return ResponseEntity.ok(
                pedidoService.atualizarStatus(id, statusDTO.status())
        );
    }
}