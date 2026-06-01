package br.unitins.tp1.resource;

import java.util.List;

import br.unitins.tp1.dto.ModeloDTO;
import br.unitins.tp1.dto.ModeloDTOResponse;
import br.unitins.tp1.service.ModeloService;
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

@Path("/modelos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ModeloResource {

    @Inject
    ModeloService service;

    @GET
    @RolesAllowed({ "ADM", "USER" })
    public Response listarTodos(
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("pageSize") @DefaultValue("10") int pageSize,
            @QueryParam("nome") String nome) {
        return Response.ok(service.listarTodos(page, pageSize, nome)).build();
    }

    @GET
    @Path("/count")
    @RolesAllowed({ "ADM", "USER" })
    public Response count(@QueryParam("nome") String nome) {
        return Response.ok(service.count(nome)).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "ADM", "USER" })
    public Response buscarPorId(@PathParam("id") Long id) {
        ModeloDTOResponse response = service.buscarPorId(id);
        if (response == null)
            return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(response).build();
    }

    @POST
    @Transactional
    @RolesAllowed("ADM")
    public Response criar(ModeloDTO dto) {
        ModeloDTOResponse response = service.criar(dto);
        return Response.ok(response).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    @RolesAllowed("ADM")
    public Response atualizar(@PathParam("id") Long id, ModeloDTO dto) {
        ModeloDTOResponse response = service.atualizar(id, dto);
        if (response == null)
            return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(response).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    @RolesAllowed("ADM")
    public Response deletar(@PathParam("id") Long id) {
        ModeloDTOResponse response = service.buscarPorId(id);
        if (response == null)
            return Response.status(Response.Status.NOT_FOUND).build();

        service.deletar(id);
        return Response.noContent().build();
    }
}
