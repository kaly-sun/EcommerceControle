package br.unitins.tp1.repository;

import java.util.List;
import java.util.Optional;

import br.unitins.tp1.model.Controle;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ControleRepository implements PanacheRepository<Controle> {

    public List<Controle> findPaginated(int page, int pageSize, String nome) {
        if (nome != null && !nome.isBlank()) {
            return find("UPPER(nome) LIKE ?1", "%" + nome.toUpperCase() + "%")
                    .page(page, pageSize).list();
        }
        return findAll().page(page, pageSize).list();
    }

    public long countByNome(String nome) {
        if (nome != null && !nome.isBlank()) {
            return count("UPPER(nome) LIKE ?1", "%" + nome.toUpperCase() + "%");
        }
        return count();
    }

    public List<Controle> findByModelo(String modelo) {
        if (modelo == null || modelo.isBlank()) return List.of();
        return find("UPPER(modelo.nome) LIKE ?1", "%" + modelo.toUpperCase() + "%").list();
    }

    public List<Controle> findByMarca(String marca) {
        if (marca == null || marca.isBlank()) return List.of();
        return find("UPPER(marca.nome) LIKE ?1", "%" + marca.toUpperCase() + "%").list();
    }

    public List<Controle> findByPlataforma(String plataforma) {
        if (plataforma == null || plataforma.isBlank()) return List.of();
        return find("UPPER(plataforma.nome) LIKE ?1", "%" + plataforma.toUpperCase() + "%").list();
    }

    public List<Controle> findByNome(String nome) {
        if (nome == null || nome.isBlank()) return List.of();
        return find("UPPER(nome) LIKE ?1", "%" + nome.toUpperCase() + "%").list();
    }

    public List<Controle> findByCategoria(String categoria) {
        if (categoria == null || categoria.isBlank()) return List.of();
        return find(
            "SELECT DISTINCT c FROM Controle c JOIN c.categorias cat WHERE UPPER(cat.nome) LIKE ?1",
            "%" + categoria.toUpperCase() + "%"
        ).list();
    }

    /** Encontra o controle dono de um Arquivo específico (pelo id do Arquivo). */
    public Optional<Controle> findByArquivoId(Long arquivoId) {
        return find("SELECT c FROM Controle c JOIN c.arquivos a WHERE a.id = ?1", arquivoId)
                .firstResultOptional();
    }
}
