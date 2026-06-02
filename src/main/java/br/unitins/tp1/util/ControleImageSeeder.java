package br.unitins.tp1.util;

import java.io.IOException;
import java.io.InputStream;

import br.unitins.tp1.service.ControleFileServiceImpl;
import io.quarkus.arc.profile.IfBuildProfile;
import io.quarkus.runtime.StartupEvent;
import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.jboss.logging.Logger;

/**
 * Seed de imagens dos controles no perfil "dev".
 *
 * Executa após o import.sql (Priority 3000) e faz upload automático das imagens
 * que estiverem em src/main/resources/images/ para o SeaweedFS.
 *
 * Se o arquivo de imagem não existir no classpath, apenas loga um aviso e segue.
 * Para adicionar imagens: coloque arquivos PNG/JPG em src/main/resources/images/
 * com os nomes listados abaixo e reinicie o Quarkus no modo dev.
 */
@ApplicationScoped
@IfBuildProfile("dev")
public class ControleImageSeeder {

    private static final Logger LOG = Logger.getLogger(ControleImageSeeder.class);

    @Inject
    ControleFileServiceImpl fileService;

    void onStart(@Observes @Priority(3000) StartupEvent event) {
        LOG.info("[ControleImageSeeder] iniciando seed de imagens...");

        // IDs dos controles conforme import.sql → arquivo em src/main/resources/images/
        salvarImagem(1L,  "images/xbox-carbon-black.png");
        salvarImagem(2L,  "images/dualsense-galactic-purple.png");
        salvarImagem(3L,  "images/switch-pro-smash.png");
        salvarImagem(4L,  "images/dualsense-midnight-black.png");
        salvarImagem(5L,  "images/dualsense-cosmic-red.png");
        salvarImagem(6L,  "images/dualsense-stellar-blue.png");
        salvarImagem(7L,  "images/dualsense-nova-pink.png");
        salvarImagem(8L,  "images/dualsense-edge.png");
        salvarImagem(9L,  "images/dualshock4-glacier-white.png");
        salvarImagem(10L, "images/xbox-robot-white.png");
        salvarImagem(11L, "images/xbox-shock-blue.png");
        salvarImagem(12L, "images/xbox-elite-s2.png");
        salvarImagem(13L, "images/switch-pro-black.png");
        salvarImagem(14L, "images/joycon-neon.png");
        salvarImagem(15L, "images/8bitdo-pro2.png");

        LOG.info("[ControleImageSeeder] seed concluído.");
    }

    private void salvarImagem(Long controleId, String resourcePath) {
        try (InputStream input = Thread.currentThread()
                .getContextClassLoader()
                .getResourceAsStream(resourcePath)) {

            if (input == null) {
                LOG.warnf("[ControleImageSeeder] imagem não encontrada no classpath: %s — adicione o arquivo em src/main/resources/%s",
                        resourcePath, resourcePath);
                return;
            }

            byte[] bytes = input.readAllBytes();
            String nomeArquivo = resourcePath.substring(resourcePath.lastIndexOf('/') + 1);
            String mimeType = nomeArquivo.endsWith(".png") ? "image/png" : "image/jpeg";

            fileService.salvarLocal(controleId, nomeArquivo, mimeType, bytes);
            LOG.infof("[ControleImageSeeder] imagem '%s' associada ao controle %d", nomeArquivo, controleId);

        } catch (IOException e) {
            LOG.warnf(e, "[ControleImageSeeder] falha ao ler imagem: %s", resourcePath);
        } catch (Exception e) {
            LOG.warnf(e, "[ControleImageSeeder] falha ao enviar imagem '%s' para o controle %d", resourcePath, controleId);
        }
    }
}
