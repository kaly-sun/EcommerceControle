package br.unitins.tp1.service;

import java.util.List;

import org.jboss.logging.Logger;

import br.unitins.tp1.dto.PerfilUpdateDTO;
import br.unitins.tp1.dto.UsuarioDTO;
import br.unitins.tp1.dto.UsuarioResponseDTO;
import br.unitins.tp1.exception.ValidationException;
import br.unitins.tp1.model.Perfil;
import br.unitins.tp1.model.Usuario;
import br.unitins.tp1.repository.UsuarioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Status;
import jakarta.transaction.Synchronization;
import jakarta.transaction.Transactional;
import jakarta.transaction.TransactionSynchronizationRegistry;

@ApplicationScoped
public class UsuarioServiceImpl implements UsuarioService {

    private static final Logger LOG = Logger.getLogger(UsuarioServiceImpl.class);

    @Inject
    HashService hashService;

    @Inject
    UsuarioRepository repository;

    @Inject
    KeycloakUserProvisioningService keycloakUserProvisioningService;

    @Inject
    TransactionSynchronizationRegistry transactionSynchronizationRegistry;

    @Override
    public List<Usuario> findAll() {
        return repository.listAll();
    }

    @Override
    public Usuario findByLogin(String login) {
        return repository.findByLogin(login);
    }

    @Override
    public Usuario findByLoginAndSenha(String login, String senha) {
        return repository.findByLoginSenha(login, senha);
    }

    @Override
    public Usuario findById(Long id) {
        return repository.findById(id);
    }

    @Override
    @Transactional
    public UsuarioResponseDTO create(UsuarioDTO dto) {
        // 1) Valida unicidade do login no banco
        if (repository.findByLogin(dto.login()) != null) {
            throw ValidationException.of("login", "Login já cadastrado.");
        }

        // 2) Persiste no banco da aplicação
        Usuario u = new Usuario();
        u.setLogin(dto.login());
        u.setSenha(hashService.getHashSenha(dto.senha())); // mantido por compatibilidade de schema
        u.setPerfil(Perfil.USER);
        u.setEmail(dto.email());
        u.setTelefone(dto.telefone());
        u.setNome(dto.nome());
        repository.persist(u);
        repository.flush(); // garante que o ID seja gerado antes do provisionamento

        // 3) Cria o usuário no Keycloak
        keycloakUserProvisioningService.createUser(dto);

        // 4) Compensação: se a transação fizer rollback, remove o usuário do Keycloak
        registerRollbackCompensation(dto.login());

        return UsuarioResponseDTO.valueOf(u);
    }

    @Override
    @Transactional
    public UsuarioResponseDTO updateMeusDados(PerfilUpdateDTO dto, String login) {
        Usuario usuario = repository.findByLogin(login);
        if (usuario == null) {
            throw new jakarta.ws.rs.WebApplicationException("Usuário não encontrado.", 404);
        }

        // Valida senha atual — exceto para usuários com senha marcada como KEYCLOAK_MANAGED
        String senhaAtualNoBanco = usuario.getSenha();
        if (senhaAtualNoBanco != null && !senhaAtualNoBanco.equals("KEYCLOAK_MANAGED")) {
            String hashInformado = hashService.getHashSenha(dto.senhaAtual());
            if (!hashInformado.equals(senhaAtualNoBanco)) {
                throw new jakarta.ws.rs.WebApplicationException("Senha atual incorreta.", 401);
            }
        }

        usuario.setNome(dto.nome());
        usuario.setTelefone(dto.telefone());
        return UsuarioResponseDTO.valueOf(usuario);
    }

    /**
     * Registra um callback que, em caso de rollback da transação,
     * remove o usuário do Keycloak para manter consistência.
     */
    private void registerRollbackCompensation(String login) {
        transactionSynchronizationRegistry.registerInterposedSynchronization(new Synchronization() {
            @Override
            public void beforeCompletion() {
                // nada a fazer antes do commit
            }

            @Override
            public void afterCompletion(int status) {
                if (status == Status.STATUS_COMMITTED) {
                    return; // sucesso — não precisa compensar
                }
                try {
                    keycloakUserProvisioningService.deleteUser(login);
                } catch (RuntimeException e) {
                    LOG.warnf(e,
                        "Falha ao compensar usuario '%s' no Keycloak apos rollback da transacao.", login);
                }
            }
        });
    }
}
