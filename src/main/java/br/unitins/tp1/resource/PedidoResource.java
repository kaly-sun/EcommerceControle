package br.unitins.tp1.resource;

import org.eclipse.microprofile.jwt.JsonWebToken;
import org.jboss.logging.Logger;

import br.unitins.tp1.dto.PedidoDTO;
import br.unitins.tp1.model.Usuario;
import br.unitins.tp1.service.PedidoService;
import br.unitins.tp1.service.UsuarioService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

@Path("/pedidos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PedidoResource {

    @Inject
    JsonWebToken jwt;

    @Inject
    PedidoService service;

    @Inject
    UsuarioService usuarioService;

    private static final Logger LOG = Logger.getLogger(PedidoResource.class);

    // ── POST /pedidos — cria pedido para o usuário logado ────────────────────
    @POST
    @RolesAllowed("USER")
    public Response criar(@Valid PedidoDTO dto) {
        LOG.info(">>> POST /pedidos");
        Long idUsuario = resolveUsuarioId();
        return Response
                .status(Status.CREATED)
                .entity(service.createParaUsuario(dto, idUsuario))
                .build();
    }

    // ── GET /pedidos/meus — histórico do usuário logado ───────────────────────
    @GET
    @Path("/meus")
    @RolesAllowed({"USER", "ADM"})
    public Response meusPedidos() {
        LOG.info(">>> GET /pedidos/meus");
        Long idUsuario = resolveUsuarioId();
        return Response.ok(service.findByUsuario(idUsuario)).build();
    }

    // ── GET /pedidos/{id} — busca pedido por ID (ADM vê qualquer; USER só o seu) ─
    @GET
    @Path("/{id: \\d+}")
    @RolesAllowed({"ADM", "USER"})
    public Response buscarPorId(@PathParam("id") Long id) {
        LOG.info(">>> GET /pedidos/{id}");
        Long idUsuario = resolveUsuarioId();
        boolean isAdmin = jwt.getGroups().contains("ADM");
        return Response.ok(service.findByIdSeguro(id, idUsuario, isAdmin)).build();
    }

    // ── GET /pedidos/usuario/{id} — lista pedidos de um usuário (ADM) ────────
    @GET
    @Path("/usuario/{idUsuario: \\d+}")
    @RolesAllowed("ADM")
    public Response buscarPorUsuario(@PathParam("idUsuario") Long idUsuario) {
        LOG.info(">>> GET /pedidos/usuario/{idUsuario}");
        return Response.ok(service.findByUsuario(idUsuario)).build();
    }

    // ── PUT /pedidos/{id}/cancelar ────────────────────────────────────────────
    @PUT
    @Path("/{id}/cancelar")
    @RolesAllowed({"ADM", "USER"})
    public Response cancelar(@PathParam("id") Long id) {
        LOG.info(">>> PUT /pedidos/{id}/cancelar");
        Long idUsuario = resolveUsuarioId();
        service.cancelarSeguro(id, idUsuario);
        return Response.noContent().build();
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    /**
     * Resolve o ID do usuário a partir do JWT Keycloak.
     * Lê "preferred_username" (= login) e busca o usuário no banco.
     */
    private Long resolveUsuarioId() {
        String login = resolveLogin();
        Usuario usuario = usuarioService.findByLogin(login);
        if (usuario == null) {
            throw new WebApplicationException("Usuário não encontrado.", Status.UNAUTHORIZED);
        }
        return usuario.getId();
    }

    private String resolveLogin() {
        String preferred = jwt.getClaim("preferred_username");
        if (preferred != null && !preferred.isBlank()) return preferred;
        return jwt.getSubject();
    }
}
