package br.unitins.tp1.dto;

import br.unitins.tp1.model.PaisOrigem;

public record MarcaDTO(
    String nome,
    PaisOrigem paisOrigem,
    Integer anoFundacao,
    String siteOficial,
    String logo
) {}
