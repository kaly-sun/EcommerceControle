package br.unitins.tp1.service;

import java.util.Random;

import br.unitins.tp1.model.FormaPagamento;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PaymentGatewayFake {

    private final Random random = new Random();

    public boolean processarPagamento(FormaPagamento metodo, Long idPagamento) {

        return switch (metodo) {
            case PIX -> true;
            case BOLETO -> random.nextBoolean();
            case CARTAO_CREDITO, CARTAO_DEBITO -> random.nextInt(10) < 8;
        };
    }
}
