package com.petblood.api.dto;

import com.petblood.api.model.Usuario;
import lombok.Data;

@Data
public class PerfilResponse {
    private Long id;
    private String nome;
    private String email;
    private String perfil;
    private String telefone;
    private String endereco;

    public static PerfilResponse de(Usuario u) {
        PerfilResponse r = new PerfilResponse();
        r.setId(u.getId());
        r.setNome(u.getNome());
        r.setEmail(u.getEmail());
        r.setPerfil(u.getPerfil().name());
        r.setTelefone(u.getTelefone());
        r.setEndereco(u.getEndereco());
        return r;
    }
}
