package br.unitins.tp1.service;

import java.util.List;

import br.unitins.tp1.dto.PerfilUpdateDTO;
import br.unitins.tp1.dto.UsuarioDTO;
import br.unitins.tp1.dto.UsuarioResponseDTO;
import br.unitins.tp1.model.Usuario;

public interface UsuarioService {
    List<Usuario> findAll();
    Usuario findByLogin(String login);
    Usuario findByLoginAndSenha(String login, String senha);
    Usuario findById(Long id);
    UsuarioResponseDTO create(UsuarioDTO dto);

    /**
     * Atualiza nome e telefone do usuário logado após validar a senha atual.
     * @param dto dados novos + senha atual para confirmação
     * @param login login (e-mail) do usuário autenticado via JWT
     */
    UsuarioResponseDTO updateMeusDados(PerfilUpdateDTO dto, String login);
}