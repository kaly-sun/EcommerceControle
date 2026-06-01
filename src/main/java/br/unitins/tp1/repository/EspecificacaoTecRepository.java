package br.unitins.tp1.repository;

import java.util.List;

import br.unitins.tp1.model.EspecificacaoTecnica;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EspecificacaoTecRepository implements PanacheRepository<EspecificacaoTecnica> {

    public List<EspecificacaoTecnica> findPaginated(int page, int pageSize, String material) {
        if (material != null && !material.isBlank()) {
            return find("UPPER(material) LIKE ?1 OR UPPER(conectividade) LIKE ?1",
                        "%" + material.toUpperCase() + "%")
                    .page(page, pageSize).list();
        }
        return findAll().page(page, pageSize).list();
    }

    public long countByMaterial(String material) {
        if (material != null && !material.isBlank()) {
            return count("UPPER(material) LIKE ?1 OR UPPER(conectividade) LIKE ?1",
                         "%" + material.toUpperCase() + "%");
        }
        return count();
    }
}
