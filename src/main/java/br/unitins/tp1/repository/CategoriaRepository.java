package br.unitins.tp1.repository;

import java.util.List;

import br.unitins.tp1.model.Categoria;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CategoriaRepository implements PanacheRepository<Categoria> {

    public List<Categoria> findPaginated(int page, int pageSize, String nome) {
        if (nome != null && !nome.isBlank()) {
            return find("UPPER(nome) LIKE ?1 OR UPPER(descricao) LIKE ?1",
                        "%" + nome.toUpperCase() + "%")
                    .page(page, pageSize).list();
        }
        return findAll().page(page, pageSize).list();
    }

    public long countByNome(String nome) {
        if (nome != null && !nome.isBlank()) {
            return count("UPPER(nome) LIKE ?1 OR UPPER(descricao) LIKE ?1",
                         "%" + nome.toUpperCase() + "%");
        }
        return count();
    }

    public List<Categoria> findByNome(String nome) {
        return find("nome LIKE ?1", "%" + nome + "%").list();
    }
}
