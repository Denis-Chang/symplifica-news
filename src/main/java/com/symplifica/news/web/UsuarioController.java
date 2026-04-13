package com.symplifica.news.web;

import com.symplifica.news.repository.UsuarioRepository;
import com.symplifica.news.web.dto.UsuarioResponse;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;

    public UsuarioController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public List<UsuarioResponse> list() {
        return usuarioRepository.findAllByOrderByIdAsc().stream().map(UsuarioResponse::fromEntity).toList();
    }
}
