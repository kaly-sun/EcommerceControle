package br.unitins.tp1.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import br.unitins.tp1.model.FormaPagamento;
import br.unitins.tp1.model.StatusPagamento;

public record PagamentoResponseDTO(

    Long id,
    FormaPagamento metodoPagamento,
    StatusPagamento status,
    BigDecimal valor,

    Integer parcelas,
    BigDecimal valorParcela,

    String codigoPagamento,
    LocalDateTime dataCriacao,

    String ultimos4,
    String bandeira

) {}
