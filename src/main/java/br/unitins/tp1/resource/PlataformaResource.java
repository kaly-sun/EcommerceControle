package br.unitins.tp1.resource;

import java.util.List;

import br.unitins.tp1.dto.PlataformaDTO;
import br.unitins.tp1.dto.PlataformaDTOResponse;
import br.unitins.tp1.service.PlataformaService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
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

@Path("/plataformas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PlataformaResource {

    @Inject
    PlataformaService service;

    @GET
    @RolesAllowed({ "ADM", "USER" })
    public Response getAll(
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("pageSize") @DefaultValue("10") int pageSize,
            @QueryParam("nome") String nome) {
        return Response.ok(service.getAll(page, pageSize, nome)).build();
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
    public Response findById(@PathParam("id") Long id) {
        PlataformaDTOResponse response = service.findById(id);
        if (response == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(response).build();
    }

    @GET
    @Path("/search/{nome}")
    @RolesAllowed({ "ADM", "USER" })
    public Response findByNome(@PathParam("nome") String nome) {
        List<PlataformaDTOResponse> lista = service.findByNome(nome);
        return Response.ok(lista).build();
    }

    @POST
    @RolesAllowed("ADM")
    public Response create(PlataformaDTO dto) {
        if (dto == null) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
        PlataformaDTOResponse response = service.create(dto);
        return Response.ok(response).build();
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed("ADM")
    public Response update(@PathParam("id") Long id, PlataformaDTO dto) {
        if (dto == null) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
        PlataformaDTOResponse response = service.update(id, dto);
        if (response == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(response).build();
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("ADM")
    public Response delete(@PathParam("id") Long id) {
        PlataformaDTOResponse existente = service.findById(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        service.delete(id);
        return Response.noContent().build();
    }
}
