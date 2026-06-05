package br.unitins.tp1.service;

import java.util.List;

import br.unitins.tp1.dto.ControleDTOResponse;
import br.unitins.tp1.model.Controle;
import br.unitins.tp1.model.ItemDesejo;
import br.unitins.tp1.model.Usuario;
import br.unitins.tp1.repository.ControleRepository;
import br.unitins.tp1.repository.ItemDesejosRepository;
import br.unitins.tp1.repository.UsuarioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response.Status;

@ApplicationScoped
public class ListaDesejosServiceImpl implements ListaDesejosService {

    @Inject
    ItemDesejosRepository repository;

    @Inject
    UsuarioRepository usuarioRepository;

    @Inject
    ControleRepository controleRepository;

    @Override
    public List<ControleDTOResponse> findByUsuario(String login) {
        Usuario usuario = usuarioRepository.findByLogin(login);
        if (usuario == null) {
            throw new NotFoundException("Usuário não encontrado.");
        }
        return repository.findByUsuarioId(usuario.getId())
                .stream()
                .map(i -> ControleDTOResponse.valueOf(i.getControle()))
                .toList();
    }

    @Override
    @Transactional
    public void adicionar(String login, Long idControle) {
        Usuario usuario = usuarioRepository.findByLogin(login);
        if (usuario == null) {
            throw new NotFoundException("Usuário não encontrado.");
        }

        // Ignora duplicatas silenciosamente
        if (repository.existsByUsuarioIdAndControleId(usuario.getId(), idControle)) {
            return;
        }

        Controle controle = controleRepository.findById(idControle);
        if (controle == null) {
            throw new WebApplicationException("Controle não encontrado.", Status.NOT_FOUND);
        }

        ItemDesejo item = new ItemDesejo();
        item.setUsuario(usuario);
        item.setControle(controle);
        repository.persist(item);
    }

    @Override
    @Transactional
    public void remover(String login, Long idControle) {
        Usuario usuario = usuarioRepository.findByLogin(login);
        if (usuario == null) {
            throw new NotFoundException("Usuário não encontrado.");
        }
        repository.deleteByUsuarioIdAndControleId(usuario.getId(), idControle);
    }

    @Override
    public boolean contem(String login, Long idControle) {
        Usuario usuario = usuarioRepository.findByLogin(login);
        if (usuario == null) return false;
        return repository.existsByUsuarioIdAndControleId(usuario.getId(), idControle);
    }
}
