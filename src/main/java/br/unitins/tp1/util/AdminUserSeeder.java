package br.unitins.tp1.util;

import br.unitins.tp1.model.Perfil;
import br.unitins.tp1.model.Usuario;
import br.unitins.tp1.repository.UsuarioRepository;
import io.quarkus.runtime.StartupEvent;
import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;

/**
 * Garante que o usuário administrador exista no banco da aplicação.
 *
 * Executado em TODOS os perfis (dev, test, prod) ao iniciar o Quarkus.
 * A autenticação é gerenciada pelo Keycloak — a senha armazenada aqui
 * é apenas um marcador e não é usada para login.
 *
 * Credenciais de acesso ao sistema:
 *   login: admin  |  senha: 123456  (definidas no Keycloak / presstart-realm.json)
 */
@ApplicationScoped
public class AdminUserSeeder {

    private static final Logger LOG = Logger.getLogger(AdminUserSeeder.class);

    // Login do admin deve corresponder ao "username" configurado no realm Keycloak
    private static final String ADMIN_LOGIN = "admin";
    private static final String ADMIN_NOME  = "Administrador PressTart";
    private static final String ADMIN_EMAIL = "admin@presstart.local";
    private static final String ADMIN_FONE  = "00000000000";

    @Inject
    UsuarioRepository usuarioRepository;

    /**
     * Priority(2000) garante que este seeder rode DEPOIS das tabelas serem
     * criadas pelo Hibernate (Priority < 1000) mas ANTES dos seeders de imagens
     * (Priority 3000).
     */
    @Observes
    @Priority(2000)
    @Transactional
    void onStart(StartupEvent ev) {
        if (usuarioRepository.findByLogin(ADMIN_LOGIN) != null) {
            LOG.infof("[AdminUserSeeder] usuario '%s' ja existe no banco — nenhuma acao necessaria.", ADMIN_LOGIN);
            return;
        }

        Usuario admin = new Usuario();
        admin.setLogin(ADMIN_LOGIN);
        admin.setNome(ADMIN_NOME);
        admin.setEmail(ADMIN_EMAIL);
        admin.setTelefone(ADMIN_FONE);
        admin.setPerfil(Perfil.ADM);
        // Senha gerenciada pelo Keycloak — valor aqui é apenas marcador de esquema.
        // NÃO é usada para autenticação.
        admin.setSenha("KEYCLOAK_MANAGED");

        usuarioRepository.persist(admin);

        LOG.infof("[AdminUserSeeder] usuario administrador '%s' criado no banco. " +
                  "Autentique-se pelo Keycloak com a senha configurada no realm.", ADMIN_LOGIN);
    }
}
