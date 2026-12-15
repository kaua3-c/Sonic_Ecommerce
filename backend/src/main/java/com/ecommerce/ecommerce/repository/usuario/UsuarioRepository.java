package com.ecommerce.ecommerce.repository.usuario;

import com.ecommerce.ecommerce.entity.usuario.Usuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository <Usuario, Long> {
    boolean existsByEmail(@NotBlank(message = "O email é obrigatório") @Email(message = "Informe um email válido") String email);

    boolean existsByEmailAndIdNot(String email, Long id);
}
