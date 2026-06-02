package br.unitins.tp1.service;

import br.unitins.tp1.dto.AuthDTO;
import br.unitins.tp1.dto.AuthResponseDTO;

public interface KeycloakAuthService {

    AuthResponseDTO login(AuthDTO authDTO);
}
