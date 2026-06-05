package br.unitins.tp1.service;

import java.time.LocalDate;

import br.unitins.tp1.dto.CupomResponseDTO;
import br.unitins.tp1.model.Cupom;
import br.unitins.tp1.model.Usuario;
import br.unitins.tp1.repository.CupomRepository;
import br.unitins.tp1.repository.PedidoRepository;
import br.unitins.tp1.repository.UsuarioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response.Status;

@ApplicationScoped
public class CupomServiceImpl implements CupomService {

    @Inject
    CupomRepository cupomRepository;

    @Inject
    UsuarioRepository usuarioRepository;

    @Inject
    PedidoRepository pedidoRepository;

    @Override
    public CupomResponseDTO validar(String codigo, String loginUsuario) {
        // 1) Cupom existe?
        Cupom cupom = cupomRepository.findByCodigo(codigo)
                .orElseThrow(() -> new WebApplicationException(
                        "Cupom inválido ou não encontrado.", Status.UNPROCESSABLE_ENTITY));

        // 2) Está ativo?
        if (!Boolean.TRUE.equals(cupom.getAtivo())) {
            throw new WebApplicationException("Este cupom não está mais ativo.", Status.UNPROCESSABLE_ENTITY);
        }

        // 3) Está dentro da validade?
        if (cupom.getDataValidade() != null && cupom.getDataValidade().isBefore(LocalDate.now())) {
            throw new WebApplicationException("Este cupom expirou.", Status.UNPROCESSABLE_ENTITY);
        }

        // 4) Não ultrapassou o limite de usos?
        if (cupom.getUsoMaximo() != null && cupom.getUsosRealizados() >= cupom.getUsoMaximo()) {
            throw new WebApplicationException("Este cupom já atingiu o limite de usos.", Status.UNPROCESSABLE_ENTITY);
        }

        // 5) Se for exclusivo para primeira compra, verifica se o usuário já comprou
        if (Boolean.TRUE.equals(cupom.getPrimeiraCompraApenas())) {
            if (loginUsuario == null || loginUsuario.isBlank()) {
                throw new WebApplicationException(
                        "Faça login para usar este cupom de primeira compra.", Status.UNAUTHORIZED);
            }
            Usuario usuario = usuarioRepository.findByLogin(loginUsuario);
            if (usuario == null) {
                throw new WebApplicationException("Usuário não encontrado.", Status.NOT_FOUND);
            }
            long totalPedidos = pedidoRepository.count("usuario.id", usuario.getId());
            if (totalPedidos > 0) {
                throw new WebApplicationException(
                        "Este cupom é exclusivo para a primeira compra.", Status.UNPROCESSABLE_ENTITY);
            }
        }

        return CupomResponseDTO.valido(cupom);
    }
}
