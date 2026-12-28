package com.ecommerce.ecommerce.service.auth;

import com.ecommerce.ecommerce.dto.usuario.UsuarioResponseDTO;

public record LoginResponseDTO(
            String token,
            String tipo,
            UsuarioResponseDTO usuario
    ) {

    }

