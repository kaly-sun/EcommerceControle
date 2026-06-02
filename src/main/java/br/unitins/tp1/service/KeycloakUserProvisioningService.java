package br.unitins.tp1.service;

import br.unitins.tp1.dto.UsuarioDTO;

public interface KeycloakUserProvisioningService {

    /** Cria o usuário no Keycloak e atribui o perfil correspondente. */
    void createUser(UsuarioDTO dto);

    /** Remove o usuário do Keycloak pelo login. */
    void deleteUser(String login);
}
