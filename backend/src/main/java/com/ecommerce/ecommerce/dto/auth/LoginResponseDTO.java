package com.ecommerce.ecommerce.dto.auth;

import com.ecommerce.ecommerce.dto.usuario.UsuarioResponseDTO;

public record LoginResponseDTO(
            String token,
            String tipo,
            UsuarioResponseDTO usuario
    ) {

    }

