package com.ecommerce.ecommerce.service.auth;

import com.ecommerce.ecommerce.dto.usuario.UsuarioResponseDTO;
import com.ecommerce.ecommerce.entity.usuario.Usuario;
import com.ecommerce.ecommerce.repository.usuario.UsuarioRepository;
import com.ecommerce.ecommerce.service.token.TokenService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


    @Service
    public class AuthService {

        private final UsuarioRepository usuarioRepository;
        private final PasswordEncoder passwordEncoder;
        private final TokenService tokenService;

        public AuthService(
                UsuarioRepository usuarioRepository,
                PasswordEncoder passwordEncoder,
                TokenService tokenService
        ) {
            this.usuarioRepository = usuarioRepository;
            this.passwordEncoder = passwordEncoder;
            this.tokenService = tokenService;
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
    }

