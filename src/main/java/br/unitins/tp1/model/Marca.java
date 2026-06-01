package br.unitins.tp1.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "marca")
public class Marca extends DefaultEntity {

    @Column(nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(name = "paisorigem", length = 30)
    private PaisOrigem paisOrigem;

    private Integer anoFundacao;

    private String siteOficial;

    @Column(columnDefinition = "TEXT")
    private String logo;

    @OneToMany(mappedBy = "marca")
    @JsonIgnore
    private List<Controle> controles;

    
    @OneToMany(fetch = FetchType.EAGER, orphanRemoval = true, cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinTable(name = "marca_arquivo", joinColumns = @JoinColumn(name = "marca_id"), inverseJoinColumns = @JoinColumn(name = "arquivo_id", unique = true))
    private List<Arquivo> arquivos = new ArrayList<>();

    public Marca() {}

    public Marca(String nome, PaisOrigem paisOrigem, Integer anoFundacao, String siteOficial, String logo) {
        this.nome = nome;
        this.paisOrigem = paisOrigem;
        this.anoFundacao = anoFundacao;
        this.siteOficial = siteOficial;
        this.logo = logo;
    }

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

    public List<Controle> getControles() { return controles; }
    public void setControles(List<Controle> controles) { this.controles = controles; }

    public List<Arquivo> getArquivos() {
        return arquivos;
    }

    public void setArquivos(List<Arquivo> arquivos) {
        this.arquivos = arquivos;
    }

    public void addArquivo(Arquivo arquivo) {
        if (arquivo == null) {
            return;
        }
        arquivos.add(arquivo);
    }

    public void removeArquivo(Arquivo arquivo) {
        if (arquivo == null) {
            return;
        }
        arquivos.remove(arquivo);
    }
}

