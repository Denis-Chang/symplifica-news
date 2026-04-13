package com.symplifica.news.web.dto;

import com.symplifica.news.entity.Usuario;
import java.time.Instant;

public record UsuarioResponse(Long id, String nombre, String email, boolean activo, Instant fechaCreacion) {

    public static UsuarioResponse fromEntity(Usuario u) {
        return new UsuarioResponse(u.getId(), u.getNombre(), u.getEmail(), u.isActivo(), u.getFechaCreacion());
    }
}
