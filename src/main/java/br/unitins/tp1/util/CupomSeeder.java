package br.unitins.tp1.util;

import java.time.LocalDate;

import br.unitins.tp1.model.Cupom;
import br.unitins.tp1.model.TipoDesconto;
import br.unitins.tp1.repository.CupomRepository;
import io.quarkus.runtime.StartupEvent;
import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;

/**
 * Garante que os cupons padrão existam no banco ao iniciar a aplicação.
 * Roda em todos os perfis (dev, prod).
 */
@ApplicationScoped
public class CupomSeeder {

    private static final Logger LOG = Logger.getLogger(CupomSeeder.class);

    @Inject
    CupomRepository cupomRepository;

    @Observes
    @Priority(2100)   // Após AdminUserSeeder (2000) e antes do ImageSeeder (3000)
    @Transactional
    void onStart(StartupEvent ev) {
        criarSeNaoExistir(
            "PRIMEIRACOMPRA15",
            15.0,
            TipoDesconto.PERCENTUAL,
            null,                          // sem limite de usos
            LocalDate.now().plusYears(1),  // válido por 1 ano
            true                           // apenas primeira compra
        );

        criarSeNaoExistir(
            "PRESSTART10",
            10.0,
            TipoDesconto.PERCENTUAL,
            100,                           // máximo 100 usos
            LocalDate.now().plusMonths(6), // válido por 6 meses
            false                          // qualquer compra
        );
    }

    private void criarSeNaoExistir(
            String codigo, double desconto, TipoDesconto tipo,
            Integer usoMaximo, LocalDate validade, boolean primeiraCompra) {

        if (cupomRepository.existsByCodigo(codigo)) {
            LOG.infof("[CupomSeeder] cupom '%s' ja existe — nenhuma acao.", codigo);
            return;
        }

        Cupom c = new Cupom();
        c.setCodigo(codigo.toUpperCase());
        c.setDesconto(desconto);
        c.setTipo(tipo);
        c.setUsoMaximo(usoMaximo);
        c.setDataValidade(validade);
        c.setPrimeiraCompraApenas(primeiraCompra);
        c.setAtivo(true);
        cupomRepository.persist(c);

        LOG.infof("[CupomSeeder] cupom '%s' criado (%.0f%% %s%s).",
            codigo, desconto,
            tipo == TipoDesconto.PERCENTUAL ? "de desconto" : "fixo",
            primeiraCompra ? " — apenas primeira compra" : "");
    }
}
