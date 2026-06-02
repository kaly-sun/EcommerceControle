package br.unitins.tp1.dto;

/**
 * Resposta do endpoint POST /auth/login.
 * Segue o padrão do professor: apenas token e tipo (ex.: "Bearer").
 * Os dados do usuário logado são obtidos separadamente via GET /auth/me.
 */
public record AuthResponseDTO(
    String token,
    String tipo
) {}
