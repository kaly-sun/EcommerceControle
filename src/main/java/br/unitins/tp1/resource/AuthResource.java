package br.unitins.tp1.resource;

import br.unitins.tp1.dto.AuthDTO;
import br.unitins.tp1.dto.AuthResponseDTO;
import br.unitins.tp1.model.Usuario;
import br.unitins.tp1.service.HashService;
import br.unitins.tp1.service.JwtService;
import br.unitins.tp1.service.UsuarioService;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import org.eclipse.microprofile.jwt.JsonWebToken;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResource {

    @Inject
    HashService hashService;

    @Inject
    JwtService jwtService;

    @Inject
    UsuarioService usuarioService;

    @Inject
    JsonWebToken jwt;

    // ── POST /auth — mantido para compatibilidade com o frontend Angular ──────
    @POST
    public Response login(@Valid AuthDTO dto) {
        return realizarLogin(dto);
    }

    // ── POST /auth/login — padrão do professor ────────────────────────────────
    @POST
    @Path("/login")
    public Response loginComPath(@Valid AuthDTO dto) {
        return realizarLogin(dto);
    }

    // ── GET /auth/me — retorna dados do usuário logado ────────────────────────
    @GET
    @Path("/me")
    @Authenticated
    public Response me() {
        String login = jwt.getSubject();
        Usuario usuario = usuarioService.findByLogin(login);
        if (usuario == null) {
            throw new WebApplicationException("Usuário não encontrado.", Status.UNAUTHORIZED);
        }
        // Retorna dados sem token (já está autenticado)
        return Response.ok(AuthResponseDTO.valueOf(usuario, null)).build();
    }

    // ── lógica compartilhada ──────────────────────────────────────────────────
    private Response realizarLogin(AuthDTO dto) {
        String hash    = hashService.getHashSenha(dto.senha());
        Usuario usuario = usuarioService.findByLoginAndSenha(dto.login(), hash);

        if (usuario == null) {
            throw new WebApplicationException("Login ou senha inválidos.", Status.UNAUTHORIZED);
        }

        String token = jwtService.generateJwt(usuario);
        return Response.ok(AuthResponseDTO.valueOf(usuario, token))
                       .header("Authorization", "Bearer " + token)
                       .build();
    }
}
