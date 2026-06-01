package br.unitins.tp1.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "pagamento")
public class Pagamento extends DefaultEntity {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;

    // ---------------- PAGAMENTO ----------------

    @Column(nullable = false)
    private Integer parcelas;

    @Column(name = "valor_parcela", precision = 19, scale = 4)
    private BigDecimal valorParcela;

    @Enumerated(EnumType.STRING)
    @Column(name = "metodo_pagamento", length = 30, nullable = false)
    private FormaPagamento metodoPagamento;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private StatusPagamento status;

    @Column(name = "valor", precision = 19, scale = 4, nullable = false)
    private BigDecimal valor;

    @Column(name = "codigo_pagamento", columnDefinition = "text")
    private String codigoPagamento;

    @Column(name = "data_criacao")
    private LocalDateTime dataCriacao;

    // ---------------- CARTÃO ----------------

    @Column(name = "ultimos4", length = 4)
    private String ultimos4;

    @Column(name = "bandeira", length = 20)
    private String bandeira;

    // ---------------- CALLBACK ----------------

    @PrePersist
    public void prePersist() {
        if (dataCriacao == null)
            dataCriacao = LocalDateTime.now();

        if (parcelas != null && parcelas > 0 && valorParcela == null) {
            this.valorParcela = valor.divide(
                BigDecimal.valueOf(parcelas),
                2,
                RoundingMode.HALF_UP
            );
        }
    }

    // ---------------- GETTERS / SETTERS ----------------

    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }

    public Integer getParcelas() { return parcelas; }
    public void setParcelas(Integer parcelas) { this.parcelas = parcelas; }

    public BigDecimal getValorParcela() { return valorParcela; }
    public void setValorParcela(BigDecimal valorParcela) {
        this.valorParcela = valorParcela;
    }

    public FormaPagamento getMetodoPagamento() { return metodoPagamento; }
    public void setMetodoPagamento(FormaPagamento metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }

    public StatusPagamento getStatus() { return status; }
    public void setStatus(StatusPagamento status) { this.status = status; }

    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }

    public String getCodigoPagamento() { return codigoPagamento; }
    public void setCodigoPagamento(String codigoPagamento) {
        this.codigoPagamento = codigoPagamento;
    }

    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public String getUltimos4() { return ultimos4; }
    public void setUltimos4(String ultimos4) { this.ultimos4 = ultimos4; }

    public String getBandeira() { return bandeira; }
    public void setBandeira(String bandeira) { this.bandeira = bandeira; }
}
