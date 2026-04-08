package br.unitins.tp1.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import io.quarkus.scheduler.Scheduled;

@ApplicationScoped
public class PagamentoScheduler {

    @Inject
    PagamentoService pagamentoService;

    @Scheduled(every = "10s")
    void processarPagamentosPendentes() {
        pagamentoService.processarPagamentosPendentes();
    }
}

