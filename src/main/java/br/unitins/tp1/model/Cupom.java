package br.unitins.tp1.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
public class Cupom extends DefaultEntity {

    /** Código que o usuário digita no checkout. Ex: "PRIMEIRACOMPRA15" */
    @Column(nullable = false, unique = true, length = 50)
    private String codigo;

    /** Valor do desconto — percentual ou fixo conforme o tipo. */
    @Column(nullable = false)
    private Double desconto;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoDesconto tipo;

    /** Quantas vezes este cupom pode ser usado (null = ilimitado). */
    @Column(name = "uso_maximo")
    private Integer usoMaximo;

    /** Contador de quantas vezes já foi usado. */
    @Column(name = "usos_realizados", nullable = false)
    private Integer usosRealizados = 0;

    /** Se false, o cupom está desativado e não pode ser usado. */
    @Column(nullable = false)
    private Boolean ativo = true;

    /** Data de expiração (null = sem prazo). */
    @Column(name = "data_validade")
    private LocalDate dataValidade;

    /**
     * Se true, só pode ser usado por quem ainda não fez nenhuma compra.
     * Usado para o cupom de boas-vindas.
     */
    @Column(name = "primeira_compra_apenas", nullable = false)
    private Boolean primeiraCompraApenas = false;

    // ── Getters & Setters ─────────────────────────────────────────────────────

    public String getCodigo()                           { return codigo; }
    public void setCodigo(String codigo)                { this.codigo = codigo; }

    public Double getDesconto()                         { return desconto; }
    public void setDesconto(Double desconto)            { this.desconto = desconto; }

    public TipoDesconto getTipo()                       { return tipo; }
    public void setTipo(TipoDesconto tipo)              { this.tipo = tipo; }

    public Integer getUsoMaximo()                       { return usoMaximo; }
    public void setUsoMaximo(Integer usoMaximo)         { this.usoMaximo = usoMaximo; }

    public Integer getUsosRealizados()                  { return usosRealizados; }
    public void setUsosRealizados(Integer v)            { this.usosRealizados = v; }
    public void incrementarUso()                        { this.usosRealizados++; }

    public Boolean getAtivo()                           { return ativo; }
    public void setAtivo(Boolean ativo)                 { this.ativo = ativo; }

    public LocalDate getDataValidade()                  { return dataValidade; }
    public void setDataValidade(LocalDate d)            { this.dataValidade = d; }

    public Boolean getPrimeiraCompraApenas()            { return primeiraCompraApenas; }
    public void setPrimeiraCompraApenas(Boolean v)      { this.primeiraCompraApenas = v; }
}
