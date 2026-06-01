package br.unitins.tp1.resource;

import java.util.List;

import br.unitins.tp1.dto.CategoriaDTO;
import br.unitins.tp1.dto.CategoriaDTOResponse;
import br.unitins.tp1.service.CategoriaService;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/categorias")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoriaResource {

    @Inject
    CategoriaService service;


    @GET
    @PermitAll
    public Response getAll(
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("pageSize") @DefaultValue("10") int pageSize,
            @QueryParam("nome") String nome) {
        return Response.ok(service.getAll(page, pageSize, nome)).build();
    }

    @GET
    @Path("/count")
    @PermitAll
    public Response count(@QueryParam("nome") String nome) {
        return Response.ok(service.count(nome)).build();
    }

    @GET
    @Path("/{id}")
    @PermitAll
    public CategoriaDTOResponse findById(@PathParam("id") Long id) {
        return service.findById(id);
    }

    @GET
    @Path("/search/{nome}")
    @PermitAll
    public List<CategoriaDTOResponse> findByNome(@PathParam("nome") String nome) {
        return service.findByNome(nome);
    }

    @POST
    @Transactional
    @RolesAllowed({"ADM"})
    public CategoriaDTOResponse create(CategoriaDTO dto) {
        return service.create(dto);
    }

    @PUT
    @Path("/{id}")
    @Transactional
    @RolesAllowed({"ADM"})
    public CategoriaDTOResponse update(@PathParam("id") Long id, CategoriaDTO dto) {
        return service.update(id, dto);
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    @RolesAllowed({"ADM"})
    public void delete(@PathParam("id") Long id) {
        service.delete(id);
    }
}
