package br.unitins.tp1.repository;

import java.util.Optional;

import br.unitins.tp1.model.Cupom;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CupomRepository implements PanacheRepository<Cupom> {

    public Optional<Cupom> findByCodigo(String codigo) {
        return find("UPPER(codigo) = UPPER(?1)", codigo.trim()).firstResultOptional();
    }

    public boolean existsByCodigo(String codigo) {
        return count("UPPER(codigo) = UPPER(?1)", codigo.trim()) > 0;
    }
}
