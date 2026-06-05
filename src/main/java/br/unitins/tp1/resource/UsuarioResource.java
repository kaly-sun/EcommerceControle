package br.unitins.tp1.resource;

import java.util.List;

import org.eclipse.microprofile.jwt.JsonWebToken;
import org.jboss.logging.Logger;

import br.unitins.tp1.dto.PerfilUpdateDTO;
import br.unitins.tp1.dto.UsuarioDTO;
import br.unitins.tp1.dto.UsuarioResponseDTO;
import br.unitins.tp1.model.Usuario;
import br.unitins.tp1.service.UsuarioService;
import io.quarkus.security.Authenticated;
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
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

@Path("/usuarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UsuarioResource {

    @Inject
    JsonWebToken jwt;

    private static final Logger LOG = Logger.getLogger(UsuarioResource.class);

    @Inject
    UsuarioService service;

    // ── PUT /usuarios/me — atualiza dados do usuário logado ──────────────────

    @PUT
    @Path("/me")
    @Authenticated
    public Response atualizarMeusDados(@Valid PerfilUpdateDTO dto) {
        LOG.info(">>> [UsuarioResource] PUT /usuarios/me");
        String login = resolveLogin();
        return Response.ok(service.updateMeusDados(dto, login)).build();
    }

    // ── Extrai o login do JWT Keycloak ────────────────────────────────────────
    private String resolveLogin() {
        String preferred = jwt.getClaim("preferred_username");
        if (preferred != null && !preferred.isBlank()) return preferred;
        return jwt.getSubject();
    }

    // ---------------- CADASTRO PÚBLICO ----------------

    @POST
    @Path("/cadastro")
    public Response cadastrar(@Valid UsuarioDTO dto) {
        LOG.info(">>> [UsuarioResource] POST /usuarios/cadastro chamado para cadastrar novo usuário");
        return Response
            .status(Status.CREATED)
            .entity(service.create(dto))
            .build();
    }
    
    

    // ---------------- LISTAR TODOS (ADM) ----------------

    @GET
    @RolesAllowed("ADM")
    public Response buscarTodos() {
        LOG.info(">>> [UsuarioResource] GET /usuarios chamado para buscar todos os usuários");
        List<Usuario> usuarios = service.findAll();
        List<UsuarioResponseDTO> dtos = usuarios
            .stream()
            .map(UsuarioResponseDTO::valueOf)
            .toList();

        return Response.ok(dtos).build();
    }

    // ---------------- BUSCAR POR ID (ADM) ----------------

    @GET
    @Path("/{id}")
    @RolesAllowed("ADM")
    public Response buscarPorId(@PathParam("id") Long id) {
        LOG.info(">>> [UsuarioResource] GET /usuarios/{id} chamado para buscar usuário por id");
        Usuario u = service.findById(id);
        if (u == null)
            return Response.status(Status.NOT_FOUND).build();

        return Response.ok(UsuarioResponseDTO.valueOf(u)).build();
    }

    // ---------------- BUSCAR POR LOGIN (ADM) ----------------

    @GET
    @Path("/find/login/{login}")
    @RolesAllowed("ADM")
    public Response buscarPorLogin(@PathParam("login") String login) {
        LOG.info(">>> [UsuarioResource] GET /usuarios/find/login/{login} chamado para buscar usuário por login");
        Usuario u = service.findByLogin(login);
        if (u == null)
            return Response.status(Status.NOT_FOUND).build();

        return Response.ok(UsuarioResponseDTO.valueOf(u)).build();
    }


    @GET
    @Path("/find/auth")
    @RolesAllowed("ADM")
    public Response buscarPorLoginESenha(
        @QueryParam("login") String login,
        @QueryParam("senha") String senha
    ) {
        LOG.info(">>> [UsuarioResource] GET /usuarios/find/auth chamado para buscar usuário por login e senha");
        Usuario u = service.findByLoginAndSenha(login, senha);
        if (u == null)
            return Response.status(Status.NOT_FOUND).build();

        return Response.ok(UsuarioResponseDTO.valueOf(u)).build();
    }
}
