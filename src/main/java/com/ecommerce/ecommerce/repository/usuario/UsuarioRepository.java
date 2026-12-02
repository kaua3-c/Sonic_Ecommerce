package com.ecommerce.ecommerce.repository.usuario;

import com.ecommerce.ecommerce.entity.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository  extends JpaRepository <Usuario, Long> {
}
