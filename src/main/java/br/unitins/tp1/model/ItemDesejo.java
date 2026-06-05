package br.unitins.tp1.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

/**
 * Representa um item na lista de desejos de um usuário.
 * A combinação (usuario, controle) é única — não duplica itens.
 */
@Entity
@Table(
    name = "item_desejo",
    uniqueConstraints = @UniqueConstraint(columnNames = {"id_usuario", "id_controle"})
)
public class ItemDesejo extends DefaultEntity {

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_controle", nullable = false)
    private Controle controle;

    @Column(name = "adicionado_em", nullable = false)
    private LocalDateTime adicionadoEm = LocalDateTime.now();

    public Usuario getUsuario()                       { return usuario; }
    public void setUsuario(Usuario usuario)           { this.usuario = usuario; }

    public Controle getControle()                     { return controle; }
    public void setControle(Controle controle)        { this.controle = controle; }

    public LocalDateTime getAdicionadoEm()            { return adicionadoEm; }
    public void setAdicionadoEm(LocalDateTime t)      { this.adicionadoEm = t; }
}
