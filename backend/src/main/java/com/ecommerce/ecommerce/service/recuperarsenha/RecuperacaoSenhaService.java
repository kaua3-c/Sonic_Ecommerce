package com.ecommerce.ecommerce.service.recuperarsenha;


import com.ecommerce.ecommerce.entity.usuario.Usuario;
import com.ecommerce.ecommerce.entity.tokenredefinicaosenha.TokenRedefinicaoSenha;
import com.ecommerce.ecommerce.repository.tokenRedefinicaoSenha.TokenRedefinicaoSenhaRepository;
import com.ecommerce.ecommerce.service.email.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Value;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.OffsetDateTime;
import java.util.Base64;
import java.util.HexFormat;


@Service
@RequiredArgsConstructor
public class RecuperacaoSenhaService {

    @Value("${app.frontend.url}")
    private String frontendUrl;

    private final EmailService emailService;
    private final TokenRedefinicaoSenhaRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    @Transactional
    public String gerarToken(Usuario usuario) {

         tokenRepository.deleteAllByUsuario(usuario);

         byte[] bytes = new byte[32];
        SECURE_RANDOM.nextBytes(bytes);


        String token = Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);


        String tokenHash = calcularHash(token);


        TokenRedefinicaoSenha novoToken = new TokenRedefinicaoSenha();
        novoToken.setUsuario(usuario);
        novoToken.setTokenHash(tokenHash);
        novoToken.setDataExpiracao(OffsetDateTime.now().plusMinutes(30));
        novoToken.setUtilizado(false);

        tokenRepository.save(novoToken);


        String link = frontendUrl + "/redefinir-senha?token=" + token;


        String mensagem = """
        Olá, %s!

        Recebemos uma solicitação para redefinir sua senha no Sonic E-commerce.

        Para criar uma nova senha, acesse o link abaixo:

        %s

        Este link é válido por 30 minutos e pode ser utilizado apenas uma vez.

        Se você não solicitou essa alteração, ignore este e-mail.

        Atenciosamente,
        Equipe Sonic E-commerce.
        """.formatted(usuario.getNome(), link);

        emailService.enviarEmail(
                usuario.getEmail(),
                "Redefinição de senha - Sonic E-commerce",
                mensagem
        );

        return token;
    }

    private String calcularHash(String token) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(token.getBytes());

            return HexFormat.of().formatHex(hash);

        } catch (Exception e) {
            throw new IllegalStateException("Erro ao gerar hash do token.", e);
        }
    }
    @Transactional
    public void redefinirSenha(String token, String novaSenha) {

        String tokenHash = calcularHash(token);

        TokenRedefinicaoSenha tokenSalvo = tokenRepository
                .findByTokenHash(tokenHash)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Token inválido ou inexistente."
                ));

        if (tokenSalvo.isUtilizado()) {
            throw new IllegalArgumentException("Este token já foi utilizado.");
        }

        if (tokenSalvo.getDataExpiracao().isBefore(OffsetDateTime.now())) {
            throw new IllegalArgumentException("Este token expirou.");
        }

        Usuario usuario = tokenSalvo.getUsuario();

        usuario.setSenha(passwordEncoder.encode(novaSenha));

        tokenSalvo.setUtilizado(true);

        tokenRepository.deleteAllByUsuario(usuario);
    }
}