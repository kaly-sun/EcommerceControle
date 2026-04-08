package br.unitins.tp1.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PagamentoDTO(

    @NotBlank
    String metodoPagamento,

    String numeroCartao,
    String nomeImpresso,
    String validade,

    @NotNull
    @Min(1)
    @Max(12)
    Integer parcelas
) {}
