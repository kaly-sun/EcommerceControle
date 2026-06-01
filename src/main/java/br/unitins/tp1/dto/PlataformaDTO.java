package br.unitins.tp1.dto;

import br.unitins.tp1.model.TipoPlataforma;

public record PlataformaDTO(
    String nome,
    String fabricante,
    String geracao,
    Integer anoLancamento,
    TipoPlataforma tipo
) {}
