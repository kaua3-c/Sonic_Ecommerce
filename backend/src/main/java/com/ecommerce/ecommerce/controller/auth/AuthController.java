package com.ecommerce.ecommerce.controller.auth;

import com.ecommerce.ecommerce.dto.auth.LoginRequestDTO;
import com.ecommerce.ecommerce.dto.recuperarsenha.RedefinirSenhaDTO;
import com.ecommerce.ecommerce.dto.recuperarsenha.SolicitarRedefinicaoDTO;
import com.ecommerce.ecommerce.service.auth.AuthService;
import com.ecommerce.ecommerce.dto.auth.LoginResponseDTO;
import com.ecommerce.ecommerce.service.email.EmailService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {


    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO dados
    ) {
        LoginResponseDTO resposta = authService.autenticar(
                dados.email(),
                dados.senha()
        );

        return ResponseEntity.ok(resposta);
    }
    @PostMapping("/solicitar-redefinicao")
    public ResponseEntity<String> solicitarRedefinicao(
            @Valid @RequestBody SolicitarRedefinicaoDTO dados) {

        authService.solicitarRedefinicao(dados.email());

        return ResponseEntity.ok(
                "Se o e-mail estiver cadastrado, você receberá as instruções para redefinir sua senha."
        );
    }
    @PostMapping("/redefinir-senha")
    public ResponseEntity<String> redefinirSenha(
            @Valid @RequestBody RedefinirSenhaDTO dados) {

        authService.redefinirSenha(dados);

        return ResponseEntity.ok("Senha redefinida com sucesso.");
    }

}
