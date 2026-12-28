package com.ecommerce.ecommerce.controller.auth;

import com.ecommerce.ecommerce.dto.auth.LoginRequestDTO;
import com.ecommerce.ecommerce.service.auth.AuthService;
import com.ecommerce.ecommerce.service.auth.LoginResponseDTO;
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
}
