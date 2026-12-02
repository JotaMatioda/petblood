package com.petblood.api.controller;

import com.petblood.api.dto.PerfilRequest;
import com.petblood.api.dto.PerfilResponse;
import com.petblood.api.model.Usuario;
import com.petblood.api.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;

    @GetMapping("/perfil")
    public ResponseEntity<PerfilResponse> perfil(@AuthenticationPrincipal UserDetails userDetails) {
        Usuario u = usuarioRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return ResponseEntity.ok(PerfilResponse.de(u));
    }

    @PutMapping("/perfil")
    public ResponseEntity<PerfilResponse> atualizar(@RequestBody PerfilRequest request,
                                                     @AuthenticationPrincipal UserDetails userDetails) {
        Usuario u = usuarioRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        if (request.getTelefone() != null) u.setTelefone(request.getTelefone());
        if (request.getEndereco() != null) u.setEndereco(request.getEndereco());
        usuarioRepository.save(u);
        return ResponseEntity.ok(PerfilResponse.de(u));
    }
}
