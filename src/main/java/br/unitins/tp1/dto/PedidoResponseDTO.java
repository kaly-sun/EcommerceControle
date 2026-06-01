package br.unitins.tp1.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import br.unitins.tp1.model.StatusCompra;

public record PedidoResponseDTO(

    Long id,
    LocalDateTime dataCriacao,
    BigDecimal total,
    StatusCompra status,
    String observacao,

    EnderecoEntregaResponseDTO endereco,

    List<ItemPedidoResponseDTO> itens,

    PagamentoResponseDTO pagamento
) {}
