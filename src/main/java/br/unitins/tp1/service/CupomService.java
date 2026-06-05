package br.unitins.tp1.service;

import br.unitins.tp1.dto.CupomResponseDTO;

public interface CupomService {

    /**
     * Valida um código de cupom para o usuário logado.
     * Verifica: existência, ativo, validade, limite de usos e (se necessário)
     * se é a primeira compra do usuário.
     *
     * @param codigo código digitado pelo usuário
     * @param loginUsuario login do usuário (null = usuário não logado)
     * @return DTO com desconto e mensagem de sucesso
     * @throws jakarta.ws.rs.WebApplicationException 422 se o cupom for inválido
     */
    CupomResponseDTO validar(String codigo, String loginUsuario);
}
