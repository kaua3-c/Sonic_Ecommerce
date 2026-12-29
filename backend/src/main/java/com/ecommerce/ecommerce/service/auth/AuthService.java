package com.ecommerce.ecommerce.service.auth;

import com.ecommerce.ecommerce.dto.auth.LoginResponseDTO;
import com.ecommerce.ecommerce.dto.recuperarsenha.RedefinirSenhaDTO;
import com.ecommerce.ecommerce.dto.usuario.UsuarioResponseDTO;
import com.ecommerce.ecommerce.entity.usuario.Usuario;
import com.ecommerce.ecommerce.repository.usuario.UsuarioRepository;
import com.ecommerce.ecommerce.service.recuperarsenha.RecuperacaoSenhaService;
import com.ecommerce.ecommerce.service.token.TokenService;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


    @Service
    public class AuthService {

        private final UsuarioRepository usuarioRepository;
        private final PasswordEncoder passwordEncoder;
        private final TokenService tokenService;
        private final RecuperacaoSenhaService recuperacaoSenhaService;

        public AuthService(
                UsuarioRepository usuarioRepository,
                PasswordEncoder passwordEncoder,
                TokenService tokenService, RecuperacaoSenhaService recuperacaoSenhaService
        ) {
            this.usuarioRepository = usuarioRepository;
            this.passwordEncoder = passwordEncoder;
            this.tokenService = tokenService;
            this.recuperacaoSenhaService = recuperacaoSenhaService;
        }

        public LoginResponseDTO autenticar(String email, String senha) {

            Usuario usuario = usuarioRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("Email ou senha inválidos"));

            if (!passwordEncoder.matches(senha, usuario.getSenha())) {
                throw new RuntimeException("Email ou senha inválidos");
            }

            String token = tokenService.gerarToken(usuario.getEmail());

            UsuarioResponseDTO usuarioDTO = new UsuarioResponseDTO(
                    usuario.getId(),
                    usuario.getNome(),
                    usuario.getEmail()
            );

            return new LoginResponseDTO(
                    token,
                    "Bearer",
                    usuarioDTO
            );
        }

        @Transactional
        public void redefinirSenha(RedefinirSenhaDTO dados) {

            if (!dados.novaSenha().equals(dados.confirmarSenha())) {
                throw new IllegalArgumentException("As senhas não coincidem.");
            }

            recuperacaoSenhaService.redefinirSenha(
                    dados.token(),
                    dados.novaSenha()
            );
        }

        @Transactional
        public void solicitarRedefinicao(String email) {

            usuarioRepository.findByEmail(email)
                    .ifPresent(usuario -> {
                        String token = recuperacaoSenhaService.gerarToken(usuario);

                        // O envio do e-mail será implementado posteriormente.
                    });
        }
    }

