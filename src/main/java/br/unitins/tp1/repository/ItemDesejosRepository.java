package br.unitins.tp1.repository;

import java.util.List;
import java.util.Optional;

import br.unitins.tp1.model.ItemDesejo;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ItemDesejosRepository implements PanacheRepository<ItemDesejo> {

    public List<ItemDesejo> findByUsuarioId(Long idUsuario) {
        return list("usuario.id", idUsuario);
    }

    public Optional<ItemDesejo> findByUsuarioIdAndControleId(Long idUsuario, Long idControle) {
        return find("usuario.id = ?1 AND controle.id = ?2", idUsuario, idControle)
                .firstResultOptional();
    }

    public boolean existsByUsuarioIdAndControleId(Long idUsuario, Long idControle) {
        return count("usuario.id = ?1 AND controle.id = ?2", idUsuario, idControle) > 0;
    }

    public void deleteByUsuarioIdAndControleId(Long idUsuario, Long idControle) {
        delete("usuario.id = ?1 AND controle.id = ?2", idUsuario, idControle);
    }
}
