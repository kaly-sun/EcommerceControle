package br.unitins.tp1.resource;

import br.unitins.tp1.dto.AuthDTO;
import br.unitins.tp1.dto.AuthResponseDTO;
import br.unitins.tp1.dto.UsuarioResponseDTO;
import br.unitins.tp1.model.Usuario;
import br.unitins.tp1.service.KeycloakAuthService;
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
    UsuarioService usuarioService;

    @Inject
    KeycloakAuthService keycloakAuthService;

    @Inject
    JsonWebToken jwt;

    /**
     * POST /auth/login
     * 1. Autentica no Keycloak via password grant → obtém o token
     * 2. Verifica que o usuário existe no banco da aplicação
     * 3. Retorna {token, tipo} para o Angular
     */
    @POST
    @Path("/login")
    public Response login(@Valid AuthDTO dto) {
        // Autentica no Keycloak
        AuthResponseDTO authResponse = keycloakAuthService.login(dto);

        // Garante que o usuário existe na base da aplicação
        Usuario usuario = usuarioService.findByLogin(dto.login());
        if (usuario == null) {
            throw new WebApplicationException(
                    "Usuário autenticado no Keycloak, mas não cadastrado na API.",
                    Status.FORBIDDEN);
        }

        return Response.ok(authResponse)
                       .header("Authorization", authResponse.tipo() + " " + authResponse.token())
                       .build();
    }

    /**
     * GET /auth/me
     * Retorna os dados do usuário logado a partir do token Keycloak.
     * O campo "preferred_username" do JWT é o "login" do usuário na aplicação.
     */
    @GET
    @Path("/me")
    @Authenticated
    public Response me() {
        String login = resolveLogin();
        Usuario usuario = usuarioService.findByLogin(login);

        if (usuario == null) {
            throw new WebApplicationException("Usuário não encontrado.", Status.UNAUTHORIZED);
        }

        return Response.ok(UsuarioResponseDTO.valueOf(usuario)).build();
    }

    /**
     * Extrai o login do usuário do token Keycloak.
     * Tenta primeiro "preferred_username" (campo padrão do Keycloak),
     * depois "upn" e por último o "sub".
     */
    private String resolveLogin() {
        String preferredUsername = jwt.getClaim("preferred_username");
        if (preferredUsername != null && !preferredUsername.isBlank()) {
            return preferredUsername;
        }

        String upn = jwt.getClaim("upn");
        if (upn != null && !upn.isBlank()) {
            return upn;
        }

        return jwt.getSubject();
    }
}
