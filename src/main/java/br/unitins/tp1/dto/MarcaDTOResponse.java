package br.unitins.tp1.dto;

import java.util.List;
import java.util.stream.Collectors;

import br.unitins.tp1.model.Marca;
import br.unitins.tp1.model.PaisOrigem;

public class MarcaDTOResponse {

    private Long id;
    private String nome;
    private PaisOrigem paisOrigem;
    private Integer anoFundacao;
    private String siteOficial;

    /**
     * Logo legada em Base64 (mantida para compatibilidade com dados do import.sql).
     * Quando imagens não estiver vazio, o frontend deve preferir o primeiro FID.
     */
    private String logo;

    /**
     * FIDs das imagens armazenadas no SeaweedFS.
     * O frontend monta a URL: GET /marcas/image/download/{fid}
     */
    private List<String> imagens;

    public MarcaDTOResponse() {}

    public MarcaDTOResponse(Marca marca) {
        this.id          = marca.getId();
        this.nome        = marca.getNome();
        this.paisOrigem  = marca.getPaisOrigem();
        this.anoFundacao = marca.getAnoFundacao();
        this.siteOficial = marca.getSiteOficial();
        this.logo        = marca.getLogo();
        this.imagens     = marca.getArquivos() != null
                ? marca.getArquivos().stream().map(a -> a.getFid()).collect(Collectors.toList())
                : List.of();
    }

    public static MarcaDTOResponse valueOf(Marca marca) {
        return new MarcaDTOResponse(marca);
    }

    // ── getters / setters ────────────────────────────────────────────────────

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public PaisOrigem getPaisOrigem() { return paisOrigem; }
    public void setPaisOrigem(PaisOrigem paisOrigem) { this.paisOrigem = paisOrigem; }

    public Integer getAnoFundacao() { return anoFundacao; }
    public void setAnoFundacao(Integer anoFundacao) { this.anoFundacao = anoFundacao; }

    public String getSiteOficial() { return siteOficial; }
    public void setSiteOficial(String siteOficial) { this.siteOficial = siteOficial; }

    public String getLogo() { return logo; }
    public void setLogo(String logo) { this.logo = logo; }

    public List<String> getImagens() { return imagens; }
    public void setImagens(List<String> imagens) { this.imagens = imagens; }
}
