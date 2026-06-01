package br.unitins.tp1.service;

import java.io.IOException;

import org.jboss.resteasy.reactive.multipart.FileUpload;

/**
 * Contrato para upload, download e remoção de arquivos no SeaweedFS.
 * Cada entidade que tiver galeria de imagens terá sua própria implementação.
 */
public interface FileService {

    /**
     * Faz upload de um arquivo para o SeaweedFS e persiste os metadados
     * associando-os à entidade identificada por {@code id}.
     *
     * @param id   identificador da entidade dona do arquivo
     * @param file arquivo recebido via multipart/form-data
     */
    void salvar(Long id, FileUpload file) throws IOException;

    /**
     * Baixa o conteúdo de um arquivo pelo seu FID no SeaweedFS.
     *
     * @param fid identificador único do arquivo no SeaweedFS
     * @return registro com bytes, content-type e nome original
     */
    ArquivoDownload download(String fid);

    /**
     * Remove o arquivo do SeaweedFS (best-effort) e apaga os metadados do banco.
     *
     * @param fid identificador único do arquivo no SeaweedFS
     */
    void remover(String fid);
}
