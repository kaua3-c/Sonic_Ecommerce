package com.ecommerce.ecommerce.repository.tokenRedefinicaoSenha;

import com.ecommerce.ecommerce.entity.tokenredefinicaosenha.TokenRedefinicaoSenha;
import com.ecommerce.ecommerce.entity.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TokenRedefinicaoSenhaRepository
        extends JpaRepository<TokenRedefinicaoSenha, Long> {

    Optional<TokenRedefinicaoSenha> findByTokenHash(String tokenHash);

    void deleteAllByUsuario(Usuario usuario);
}