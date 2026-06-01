package br.unitins.tp1.dto;

import br.unitins.tp1.model.FormaPagamento;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record PagamentoDTO(

    @NotNull
    FormaPagamento metodoPagamento,

    String numeroCartao,
    String nomeImpresso,
    String validade,

    @NotNull
    @Min(1)
    @Max(12)
    Integer parcelas
) {}
