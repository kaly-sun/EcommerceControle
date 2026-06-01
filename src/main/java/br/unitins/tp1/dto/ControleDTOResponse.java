package br.unitins.tp1.dto;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import br.unitins.tp1.model.Controle;

public record ControleDTOResponse(
    Long id,
    String nome,
    Double preco,
    String cor,
    Integer estoque,
    String descricao,
    LocalDate dataLancamento,

    Long idMarca,
    String marca,

    Long idPlataforma,
    String plataforma,

    Long idModelo,
    String modelo,

    Long idEspecificacaoTecnica,

    List<Long> idsCategorias,
    List<String> categorias,

    /** FIDs das imagens armazenadas no SeaweedFS.
     *  O frontend monta a URL: GET /controles/image/download/{fid}  */
    List<String> imagens
) {
    public static ControleDTOResponse valueOf(Controle controle) {
        return new ControleDTOResponse(
            controle.getId(),
            controle.getNome(),
            controle.getPreco(),
            controle.getCor(),
            controle.getEstoque(),
            controle.getDescricao(),
            controle.getDataLancamento(),

            controle.getMarca() != null ? controle.getMarca().getId() : null,
            controle.getMarca() != null ? controle.getMarca().getNome() : null,

            controle.getPlataforma() != null ? controle.getPlataforma().getId() : null,
            controle.getPlataforma() != null ? controle.getPlataforma().getNome() : null,

            controle.getModelo() != null ? controle.getModelo().getId() : null,
            controle.getModelo() != null ? controle.getModelo().getNome() : null,

            controle.getEspecificacaoTecnica() != null
                ? controle.getEspecificacaoTecnica().getId()
                : null,

            controle.getCategorias() != null
                ? controle.getCategorias().stream().map(c -> c.getId()).collect(Collectors.toList())
                : List.of(),

            controle.getCategorias() != null
                ? controle.getCategorias().stream().map(c -> c.getNome()).collect(Collectors.toList())
                : List.of(),

            // Imagens: retorna os FIDs dos arquivos no SeaweedFS
            controle.getArquivos() != null
                ? controle.getArquivos().stream().map(a -> a.getFid()).collect(Collectors.toList())
                : List.of()
        );
    }
}
