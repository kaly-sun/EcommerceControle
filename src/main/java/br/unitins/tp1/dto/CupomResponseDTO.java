package br.unitins.tp1.dto;

import br.unitins.tp1.model.Cupom;
import br.unitins.tp1.model.TipoDesconto;

public record CupomResponseDTO(
    String codigo,
    Double desconto,
    TipoDesconto tipo,
    Boolean primeiraCompraApenas,
    String mensagem
) {
    public static CupomResponseDTO valido(Cupom cupom) {
        String msg = cupom.getTipo() == TipoDesconto.PERCENTUAL
                ? "Cupom aplicado! " + cupom.getDesconto().intValue() + "% de desconto."
                : "Cupom aplicado! R$ " + String.format("%.2f", cupom.getDesconto()) + " de desconto.";
        return new CupomResponseDTO(
            cupom.getCodigo().toUpperCase(),
            cupom.getDesconto(),
            cupom.getTipo(),
            cupom.getPrimeiraCompraApenas(),
            msg
        );
    }
}
