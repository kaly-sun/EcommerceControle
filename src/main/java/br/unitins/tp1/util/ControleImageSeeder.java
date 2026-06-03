package br.unitins.tp1.util;

import br.unitins.tp1.repository.ControleRepository;
import br.unitins.tp1.service.ControleFileServiceImpl;
import io.quarkus.arc.profile.IfBuildProfile;
import io.quarkus.runtime.StartupEvent;
import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.jboss.logging.Logger;

import java.io.IOException;
import java.io.InputStream;

/**
 * Seed de imagens dos controles no perfil "dev".
 *
 * Com a remoção do import.sql, as imagens agora são enviadas pelo painel ADM
 * do e-commerce (PATCH /controles/image/upload). Este seeder só é útil para
 * pré-popular imagens em controles que já existam no banco (criados via painel).
 *
 * Para ativar: coloque arquivos PNG em src/main/resources/images/ com o nome
 * exato do controle e chame salvarImagem(idDoControleNoBanco, "images/nome.png")
 * para cada controle desejado.
 *
 * Por padrão este seeder não faz nada (nenhuma chamada ativa) para não gerar
 * erros com IDs inexistentes.
 */
@ApplicationScoped
@IfBuildProfile("dev")
public class ControleImageSeeder {

    private static final Logger LOG = Logger.getLogger(ControleImageSeeder.class);

    @Inject
    ControleFileServiceImpl fileService;

    @Inject
    ControleRepository controleRepository;

    void onStart(@Observes @Priority(3000) StartupEvent event) {
        long totalControles = controleRepository.count();

        if (totalControles == 0) {
            LOG.info("[ControleImageSeeder] nenhum controle cadastrado — aguardando inserção via painel ADM.");
            return;
        }

        LOG.infof("[ControleImageSeeder] %d controle(s) encontrado(s). " +
                  "Para associar imagens, faça upload pelo painel ADM (PATCH /controles/image/upload) " +
                  "ou adicione chamadas a salvarImagem() neste seeder com os IDs corretos.", totalControles);

        // Exemplo: descomente e ajuste os IDs após criar os controles pelo painel.
        // salvarImagem(1L, "images/dualsense.png");
        // salvarImagem(2L, "images/xbox.png");
    }

    /**
     * Utilitário para associar uma imagem a um controle existente.
     * Só faz upload se o controle ainda não tiver imagem.
     */
    private void salvarImagem(Long controleId, String resourcePath) {
        try (InputStream input = Thread.currentThread()
                .getContextClassLoader()
                .getResourceAsStream(resourcePath)) {

            if (input == null) {
                LOG.warnf("[ControleImageSeeder] imagem não encontrada no classpath: %s", resourcePath);
                return;
            }

            byte[] bytes = input.readAllBytes();
            String nomeArquivo = resourcePath.substring(resourcePath.lastIndexOf('/') + 1);
            String mimeType = nomeArquivo.endsWith(".png") ? "image/png" : "image/jpeg";

            fileService.salvarLocal(controleId, nomeArquivo, mimeType, bytes);
            LOG.infof("[ControleImageSeeder] imagem '%s' associada ao controle %d", nomeArquivo, controleId);

        } catch (IOException e) {
            LOG.warnf(e, "[ControleImageSeeder] falha ao ler: %s", resourcePath);
        } catch (Exception e) {
            LOG.warnf(e, "[ControleImageSeeder] falha ao enviar '%s' para controle %d", resourcePath, controleId);
        }
    }
}
