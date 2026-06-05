package br.unitins.tp1.service;

import java.util.List;

import br.unitins.tp1.dto.ControleDTOResponse;

public interface ListaDesejosService {

    /** Retorna todos os controles na lista de desejos do usuário. */
    List<ControleDTOResponse> findByUsuario(String login);

    /** Adiciona um controle à lista. Ignora silenciosamente se já existir. */
    void adicionar(String login, Long idControle);

    /** Remove um controle da lista. Ignora silenciosamente se não existir. */
    void remover(String login, Long idControle);

    /** Verifica se um controle está na lista do usuário. */
    boolean contem(String login, Long idControle);
}
