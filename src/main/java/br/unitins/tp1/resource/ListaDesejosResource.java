package br.unitins.tp1.resource;

import org.eclipse.microprofile.jwt.JsonWebToken;

import br.unitins.tp1.service.ListaDesejosService;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/desejos")
@Authenticated
@Produces(MediaType.APPLICATION_JSON)
public class ListaDesejosResource {

    @Inject
    JsonWebToken jwt;

    @Inject
    ListaDesejosService service;

    /** GET /desejos — lista os controles favoritos do usuário logado */
    @GET
    public Response meusFavoritos() {
        return Response.ok(service.findByUsuario(resolveLogin())).build();
    }

    /** POST /desejos/{idControle} — adiciona à lista de desejos */
    @POST
    @Path("/{idControle: \\d+}")
    public Response adicionar(@PathParam("idControle") Long idControle) {
        service.adicionar(resolveLogin(), idControle);
        return Response.noContent().build();
    }

    /** DELETE /desejos/{idControle} — remove da lista de desejos */
    @DELETE
    @Path("/{idControle: \\d+}")
    public Response remover(@PathParam("idControle") Long idControle) {
        service.remover(resolveLogin(), idControle);
        return Response.noContent().build();
    }

    /** GET /desejos/{idControle}/check — verifica se o controle está na lista */
    @GET
    @Path("/{idControle: \\d+}/check")
    public Response check(@PathParam("idControle") Long idControle) {
        boolean contem = service.contem(resolveLogin(), idControle);
        return Response.ok(contem).build();
    }

    private String resolveLogin() {
        String preferred = jwt.getClaim("preferred_username");
        if (preferred != null && !preferred.isBlank()) return preferred;
        return jwt.getSubject();
    }
}
