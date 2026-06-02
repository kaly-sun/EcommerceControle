package br.unitins.tp1.dto;

import br.unitins.tp1.model.Perfil;
import br.unitins.tp1.model.Usuario;

/**
 * DTO de resposta para usuário. Nunca expõe a senha.
 * O campo "login" é mapeado como "login" no JSON — o Angular lê esse valor
 * como identificador do usuário logado.
 * O campo "perfil" serializa como {"id": 1, "nome": "Adm"} graças ao
 * @JsonFormat(shape = JsonFormat.Shape.OBJECT) do enum Perfil.
 */
public record UsuarioResponseDTO(
    Long id,
    String nome,
    String login,
    String email,
    String telefone,
    Perfil perfil
) {

    public static UsuarioResponseDTO valueOf(Usuario usuario) {
        if (usuario == null) return null;
        return new UsuarioResponseDTO(
            usuario.getId(),
            usuario.getNome(),
            usuario.getLogin(),
            usuario.getEmail(),
            usuario.getTelefone(),
            usuario.getPerfil()
        );
    }
}
