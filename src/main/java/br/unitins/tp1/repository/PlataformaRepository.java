package br.unitins.tp1.repository;

import java.util.List;

import br.unitins.tp1.model.Plataforma;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PlataformaRepository implements PanacheRepository<Plataforma> {

    public List<Plataforma> findPaginated(int page, int pageSize, String nome) {
        if (nome != null && !nome.isBlank()) {
            return find("UPPER(nome) LIKE ?1 OR UPPER(fabricante) LIKE ?1",
                        "%" + nome.toUpperCase() + "%")
                    .page(page, pageSize).list();
        }
        return findAll().page(page, pageSize).list();
    }

    public long countByNome(String nome) {
        if (nome != null && !nome.isBlank()) {
            return count("UPPER(nome) LIKE ?1 OR UPPER(fabricante) LIKE ?1",
                         "%" + nome.toUpperCase() + "%");
        }
        return count();
    }

    public List<Plataforma> findByNome(String nome) {
        if (nome == null || nome.isBlank()) return List.of();
        return find("UPPER(nome) LIKE ?1", "%" + nome.toUpperCase() + "%").list();
    }
}
