package br.unitins.tp1.service;

import java.math.BigDecimal;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

import br.unitins.tp1.dto.PagamentoDTO;
import br.unitins.tp1.dto.PagamentoResponseDTO;
import br.unitins.tp1.exception.ValidationException;
import br.unitins.tp1.model.FormaPagamento;
import br.unitins.tp1.model.Pagamento;
import br.unitins.tp1.model.Pedido;
import br.unitins.tp1.model.StatusCompra;
import br.unitins.tp1.model.StatusPagamento;
import br.unitins.tp1.repository.PagamentoRepository;
import br.unitins.tp1.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;


@ApplicationScoped
public class PagamentoServiceImpl implements PagamentoService {

    @Inject
    PagamentoRepository pagamentoRepository;

    @Inject
    PedidoRepository pedidoRepository;

    @Inject
    PaymentGatewayFake gateway;

    @Override
    @Transactional
    public PagamentoResponseDTO findByIdSeguro(Long idPagamento, Long idUsuarioToken, boolean isAdmin) {

        Pagamento p = pagamentoRepository.findById(idPagamento);
        if (p == null)
            throw ValidationException.of("id", "Pagamento não encontrado.");

        if (!isAdmin && !p.getPedido().getUsuario().getId().equals(idUsuarioToken))
            throw ValidationException.of("acesso", "Você não pode acessar o pagamento de outro usuário.");

        return toDTO(p);
    }

   @Override
@Transactional
public PagamentoResponseDTO pagarComCartaoSeguro(
        Long idPedido,
        PagamentoDTO dto,
        Long idUsuarioToken,
        boolean isAdmin
) {

    Pedido pedido = pedidoRepository.findById(idPedido);
    if (pedido == null)
        throw ValidationException.of("pedido", "Pedido não encontrado.");

    if (!isAdmin && !pedido.getUsuario().getId().equals(idUsuarioToken))
        throw ValidationException.of("acesso", "Acesso negado.");

    Pagamento pagamento = pedido.getPagamento();
    if (pagamento == null)
        throw ValidationException.of("pagamento", "Pedido não possui pagamento.");

    if (pagamento.getMetodoPagamento() != FormaPagamento.CARTAO_CREDITO
            && pagamento.getMetodoPagamento() != FormaPagamento.CARTAO_DEBITO)
        throw ValidationException.of("metodo", "Pagamento não é cartão.");


    if (dto.parcelas() == null || dto.parcelas() < 1 || dto.parcelas() > 12)
        throw ValidationException.of("parcelas", "Cartão permite de 1 a 12 parcelas.");

    if (dto.numeroCartao() == null || !dto.numeroCartao().matches("\\d{13,19}"))
        throw ValidationException.of("numeroCartao", "Número do cartão inválido.");

    if (dto.nomeImpresso() == null || dto.nomeImpresso().isBlank())
        throw ValidationException.of("nomeTitular", "Nome do titular é obrigatório.");

    if (dto.validade() == null || !dto.validade().matches("\\d{2}/\\d{2}"))
        throw ValidationException.of("validade", "Validade deve estar no formato MM/YY.");


    pagamento.setParcelas(dto.parcelas());
    pagamento.setValorParcela(
        pagamento.getValor()
            .divide(BigDecimal.valueOf(dto.parcelas()), 2, BigDecimal.ROUND_HALF_UP)
    );

    pagamento.setUltimos4(
        dto.numeroCartao().substring(dto.numeroCartao().length() - 4)
    );

    pagamento.setBandeira("VISA");
    pagamento.setStatus(StatusPagamento.PENDENTE);

    pagamentoRepository.persist(pagamento);

    return toDTO(pagamento);
}



    @Override
    @Transactional
    public void solicitarConfirmacao(Long idPagamento, Long idUsuarioToken) {

        Pagamento p = pagamentoRepository.findById(idPagamento);
        if (p == null)
            throw ValidationException.of("id", "Pagamento não encontrado.");

        Long dono = p.getPedido().getUsuario().getId();

        if (!dono.equals(idUsuarioToken))
            throw ValidationException.of("acesso", "Você não pode confirmar pagamento de outro usuário.");

        if (p.getStatus() == StatusPagamento.APROVADO)
            throw ValidationException.of("status", "Pagamento já está aprovado.");

        if (p.getStatus() == StatusPagamento.REJEITADO)
            throw ValidationException.of("status", "Pagamento já foi rejeitado.");

        p.setStatus(StatusPagamento.PENDENTE);
    }

    @Override
@Transactional
public PagamentoResponseDTO gerarPixParaPedidoSeguro(
        Long idPedido,
        Long idUsuarioToken,
        boolean isAdmin
) {

    Pedido pedido = pedidoRepository.findById(idPedido);
    if (pedido == null)
        throw ValidationException.of("pedido", "Pedido não encontrado.");

    if (!isAdmin && !pedido.getUsuario().getId().equals(idUsuarioToken))
        throw ValidationException.of(
            "acesso",
            "Você não pode gerar PIX para pedido de outro usuário."
        );

    Pagamento pagamento = pedido.getPagamento();
    if (pagamento == null)
        throw ValidationException.of(
            "pagamento",
            "Pedido não possui pagamento associado."
        );

    if (pagamento.getMetodoPagamento() != FormaPagamento.PIX)
        throw ValidationException.of(
            "metodo",
            "Pagamento não é do tipo PIX."
        );

    if (pagamento.getCodigoPagamento() != null)
        throw ValidationException.of(
            "pix",
            "PIX já foi gerado."
        );

    pagamento.setParcelas(1);
    pagamento.setValorParcela(pagamento.getValor());

    String txid = UUID.randomUUID().toString().replace("-", "");
    String copiaCola = gerarCodigoCopiaCola(
        txid,
        pagamento.getValor(),
        pedido.getId()
    );

    pagamento.setCodigoPagamento(copiaCola);
    pagamento.setStatus(StatusPagamento.PENDENTE);

    return toDTO(pagamento);
}

    private void validarParcelas(FormaPagamento metodo, Integer parcelas) {

        if (parcelas == null || parcelas < 1)
            throw ValidationException.of("parcelas", "Número de parcelas inválido.");

        if (metodo == FormaPagamento.PIX && parcelas != 1)
            throw ValidationException.of("parcelas", "PIX não permite parcelamento.");

        if ((metodo == FormaPagamento.CARTAO_CREDITO || metodo == FormaPagamento.CARTAO_DEBITO)
                && parcelas > 12)
            throw ValidationException.of("parcelas", "Cartão permite no máximo 12 parcelas.");
    }

    private PagamentoResponseDTO toDTO(Pagamento p) {
        return new PagamentoResponseDTO(
            p.getId(),
            p.getMetodoPagamento(),
            p.getStatus(),
            p.getValor(),
            p.getParcelas(),
            p.getValorParcela(),
            p.getCodigoPagamento(),
            p.getDataCriacao(),
            p.getUltimos4(),
            p.getBandeira()
        );
    }

private String gerarQrCodeFakeBase64(String copiaCola) {
    return Base64.getEncoder().encodeToString(copiaCola.getBytes());
}

    @Override
    @Transactional
    public void processarPagamentosPendentes() {

        List<Pagamento> pendentes = pagamentoRepository.findByStatus(StatusPagamento.PENDENTE);

        for (Pagamento p : pendentes) {

            boolean aprovado = gateway.processarPagamento(
                p.getMetodoPagamento(),
                p.getId()
            );

            if (aprovado) {
                p.setStatus(StatusPagamento.APROVADO);
                p.getPedido().setStatus(StatusCompra.PAGO);
            } else {
                p.setStatus(StatusPagamento.REJEITADO);
                p.getPedido().setStatus(StatusCompra.CANCELADO);
        
        }

        
        }
    
    }
    private String gerarCodigoCopiaCola(
        String txid,
        BigDecimal valor,
        Long idPedido
) {
    return "00020126360014BR.GOV.BCB.PIX"
         + "01" + String.format("%02d", txid.length()) + txid
         + "52040000"
         + "5303986"
         + "54" + String.format("%02d", valor.toPlainString().length()) + valor
         + "5802BR"
         + "6009SAO PAULO"
         + "62070503***"
         + "6304ABCD"
         + "-PEDIDO-" + idPedido;
}

}
