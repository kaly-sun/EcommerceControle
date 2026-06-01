package br.unitins.tp1.dto;

import br.unitins.tp1.model.Plataforma;
import br.unitins.tp1.model.TipoPlataforma;

public record PlataformaDTOResponse(
    Long id,
    String nome,
    String fabricante,
    String geracao,
    Integer anoLancamento,
    TipoPlataforma tipo
) {
    public static PlataformaDTOResponse valueOf(Plataforma plataforma) {
        return new PlataformaDTOResponse(
            plataforma.getId(),
            plataforma.getNome(),
            plataforma.getFabricante(),
            plataforma.getGeracao(),
            plataforma.getAnoLancamento(),
            plataforma.getTipo()
        );
    }
}
