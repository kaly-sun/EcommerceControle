package br.unitins.tp1.repository;

import java.util.List;

import br.unitins.tp1.model.FormaPagamento;
import br.unitins.tp1.model.Pagamento;
import br.unitins.tp1.model.StatusPagamento;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PagamentoRepository implements PanacheRepository<Pagamento> {

    public List<Pagamento> findByStatus(StatusPagamento status) {
        return find("status", status).list();
    }

    public List<Pagamento> findByMetodo(FormaPagamento metodo) {
        return find("metodoPagamento", metodo).list();
    }
}
