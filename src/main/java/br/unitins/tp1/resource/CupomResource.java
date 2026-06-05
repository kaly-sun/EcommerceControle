package br.unitins.tp1.resource;

import org.eclipse.microprofile.jwt.JsonWebToken;

import br.unitins.tp1.dto.CupomResponseDTO;
import br.unitins.tp1.dto.CupomValidarDTO;
import br.unitins.tp1.service.CupomService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/cupons")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CupomResource {

    @Inject
    CupomService service;

    @Inject
    JsonWebToken jwt;

    /**
     * POST /cupons/validar
     * Endpoint público — usuário logado ou não pode validar um cupom.
     * Se o cupom for de primeira compra, o login é obrigatório.
     */
    @POST
    @Path("/validar")
    public Response validar(@Valid CupomValidarDTO dto) {
        String login = resolveLogin();
        CupomResponseDTO resultado = service.validar(dto.codigo(), login);
        return Response.ok(resultado).build();
    }

    private String resolveLogin() {
        try {
            String preferred = jwt.getClaim("preferred_username");
            if (preferred != null && !preferred.isBlank()) return preferred;
            String sub = jwt.getSubject();
            return sub != null ? sub : null;
        } catch (Exception e) {
            return null; // usuário não logado
        }
    }
}
