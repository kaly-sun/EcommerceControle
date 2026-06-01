package br.unitins.tp1.resource;

import java.io.IOException;
import java.util.List;

import org.jboss.logging.Logger;
import org.jboss.resteasy.reactive.RestForm;
import org.jboss.resteasy.reactive.multipart.FileUpload;

import br.unitins.tp1.dto.ControleDTO;
import br.unitins.tp1.dto.ControleDTOResponse;
import br.unitins.tp1.service.ArquivoDownload;
import br.unitins.tp1.service.ControleService;
import br.unitins.tp1.service.FileService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.persistence.PersistenceException;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.ResponseBuilder;
import jakarta.ws.rs.core.Response.Status;

@Path("/controles")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ControleResource {

    private static final Logger LOG = Logger.getLogger(ControleResource.class);

    @Inject
    ControleService service;

    @Inject
    @Named("controleFileService")
    FileService fileService;

    // ── CRUD ─────────────────────────────────────────────────────────────────

    @POST
    @RolesAllowed("ADM")
    public Response create(ControleDTO dto) {
        try {
            ControleDTOResponse response = service.create(dto);
            return Response.status(Response.Status.CREATED).entity(response).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        } catch (PersistenceException e) {
            return Response.status(Response.Status.CONFLICT).build();
        } catch (Exception e) {
            return Response.serverError().build();
        }
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed("ADM")
    public Response update(@PathParam("id") Long id, ControleDTO dto) {
        try {
            ControleDTOResponse response = service.update(id, dto);
            if (response == null) return Response.status(Response.Status.NOT_FOUND).build();
            return Response.ok(response).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        } catch (PersistenceException e) {
            return Response.status(Response.Status.CONFLICT).build();
        } catch (Exception e) {
            return Response.serverError().build();
        }
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("ADM")
    public Response delete(@PathParam("id") Long id) {
        try {
            service.delete(id);
            return Response.noContent().build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        } catch (Exception e) {
            return Response.serverError().build();
        }
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "ADM", "USER" })
    public Response findById(@PathParam("id") Long id) {
        ControleDTOResponse response = service.findById(id);
        if (response == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(response).build();
    }

    @GET
    @RolesAllowed({ "ADM", "USER" })
    public Response findAll(
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("pageSize") @DefaultValue("10") int pageSize,
            @QueryParam("nome") String nome) {
        return Response.ok(service.findAll(page, pageSize, nome)).build();
    }

    @GET
    @Path("/count")
    @RolesAllowed({ "ADM", "USER" })
    public Response count(@QueryParam("nome") String nome) {
        return Response.ok(service.countByNome(nome)).build();
    }

    @GET
    @Path("/search/nome/{nome}")
    @RolesAllowed({ "ADM", "USER" })
    public Response findByNome(@PathParam("nome") String nome) {
        List<ControleDTOResponse> list = service.findByNome(nome);
        return Response.ok(list).build();
    }

    @GET
    @Path("/search/categoria/{nome}")
    @RolesAllowed({ "ADM", "USER" })
    public Response findByCategoria(@PathParam("nome") String nome) {
        List<ControleDTOResponse> list = service.findByCategoria(nome);
        return Response.ok(list).build();
    }

    // ── Imagens (SeaweedFS) ──────────────────────────────────────────────────

    /**
     * Download de uma imagem de controle pelo FID.
     * Endpoint público — frontend exibe a imagem diretamente.
     * GET /controles/image/download/{fid}
     */
    @GET
    @Path("/image/download/{fid}")
    @Produces(MediaType.APPLICATION_OCTET_STREAM)
    public Response download(@PathParam("fid") String fid) {
        ArquivoDownload dl = fileService.download(fid);
        ResponseBuilder rb = Response.ok(dl.content(), dl.contentType());
        rb.header("Content-Disposition",
                "inline; filename=\"" + dl.fileName().replace("\"", "") + "\"");
        rb.header("Cache-Control", "public, max-age=86400");
        return rb.build();
    }

    /**
     * Upload de imagem para um controle.
     * PATCH /controles/image/upload
     * Form-data: idControle (Long) + file (binary)
     */
    @PATCH
    @Path("/image/upload")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @RolesAllowed("ADM")
    public Response salvarImagem(
            @RestForm("idControle")
            @NotNull(message = "idControle é obrigatório.")
            @Min(value = 1, message = "idControle deve ser >= 1.")
            Long idControle,

            @RestForm("file")
            @NotNull(message = "Arquivo de imagem é obrigatório.")
            FileUpload file) {

        try {
            fileService.salvar(idControle, file);
            return Response.noContent().build();
        } catch (IOException e) {
            LOG.error("Erro de I/O no upload de imagem do controle " + idControle, e);
            return Response.status(Status.CONFLICT).entity("Erro ao processar arquivo.").build();
        }
    }

    /**
     * Remove uma imagem de controle pelo FID.
     * DELETE /controles/image/{fid}
     */
    @DELETE
    @Path("/image/{fid}")
    @RolesAllowed("ADM")
    public Response removerImagem(@PathParam("fid") String fid) {
        fileService.remover(fid);
        return Response.noContent().build();
    }
}
