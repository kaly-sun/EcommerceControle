package br.unitins.tp1.repository;

import java.util.List;
import java.util.Optional;

import br.unitins.tp1.model.Marca;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class MarcaRepository implements PanacheRepository<Marca> {

    public List<Marca> findPaginated(int page, int pageSize, String nome) {
        if (nome != null && !nome.isBlank()) {
            return find("LOWER(nome) LIKE LOWER(?1)", "%" + nome + "%")
                    .page(page, pageSize).list();
        }
        return findAll().page(page, pageSize).list();
    }

    public long countByNome(String nome) {
        if (nome != null && !nome.isBlank()) {
            return count("LOWER(nome) LIKE LOWER(?1)", "%" + nome + "%");
        }
        return count();
    }

    public List<Marca> findByNome(String nome) {
        if (nome == null || nome.isBlank()) return listAll();
        return find("LOWER(nome) LIKE LOWER(?1)", "%" + nome + "%").list();
    }

    /** Encontra a marca dona de um Arquivo específico (pelo id do Arquivo). */
    public Optional<Marca> findByArquivoId(Long arquivoId) {
        return find("SELECT m FROM Marca m JOIN m.arquivos a WHERE a.id = ?1", arquivoId)
                .firstResultOptional();
    }
}
