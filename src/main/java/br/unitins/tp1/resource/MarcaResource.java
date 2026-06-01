package br.unitins.tp1.resource;

import java.io.IOException;

import org.jboss.logging.Logger;
import org.jboss.resteasy.reactive.RestForm;
import org.jboss.resteasy.reactive.multipart.FileUpload;

import br.unitins.tp1.dto.MarcaDTO;
import br.unitins.tp1.dto.MarcaDTOResponse;
import br.unitins.tp1.service.ArquivoDownload;
import br.unitins.tp1.service.FileService;
import br.unitins.tp1.service.MarcaService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.transaction.Transactional;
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

@Path("/marcas")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class MarcaResource {

    private static final Logger LOG = Logger.getLogger(MarcaResource.class);

    @Inject
    MarcaService service;

    @Inject
    @Named("marcaFileService")
    FileService fileService;

    // ── CRUD ─────────────────────────────────────────────────────────────────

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
        return Response.ok(service.countByNome(nome)).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "ADM", "USER" })
    public Response buscarPorId(@PathParam("id") Long id) {
        MarcaDTOResponse dto = service.buscarPorId(id);
        if (dto == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(dto).build();
    }

    @GET
    @Path("/search/{nome}")
    @RolesAllowed({ "ADM", "USER" })
    public Response buscarPorNome(@PathParam("nome") String nome) {
        return Response.ok(service.buscarPorNome(nome)).build();
    }

    @POST
    @Transactional
    @RolesAllowed("ADM")
    public Response criar(MarcaDTO dto) {
        try {
            MarcaDTOResponse response = service.criar(dto);
            return Response.ok(response).build();
        } catch (Exception e) {
            LOG.error("Erro ao criar marca", e);
            return Response.serverError().build();
        }
    }

    @PUT
    @Path("/{id}")
    @Transactional
    @RolesAllowed("ADM")
    public Response atualizar(@PathParam("id") Long id, MarcaDTO dto) {
        MarcaDTOResponse response = service.atualizar(id, dto);
        if (response == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(response).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    @RolesAllowed("ADM")
    public Response deletar(@PathParam("id") Long id) {
        MarcaDTOResponse existente = service.buscarPorId(id);
        if (existente == null) return Response.status(Response.Status.NOT_FOUND).build();
        service.deletar(id);
        return Response.noContent().build();
    }

    // ── Imagens (SeaweedFS) ──────────────────────────────────────────────────

    /**
     * Download de uma imagem de marca pelo FID do SeaweedFS.
     * Endpoint público — qualquer um pode baixar imagens.
     * GET /marcas/image/download/{fid}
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
     * Upload de imagem para uma marca.
     * PATCH /marcas/image/upload
     * Form-data: idMarca (Long) + file (binary)
     */
    @PATCH
    @Path("/image/upload")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @RolesAllowed("ADM")
    public Response salvarImagem(
            @RestForm("idMarca")
            @NotNull(message = "idMarca é obrigatório.")
            @Min(value = 1, message = "idMarca deve ser >= 1.")
            Long idMarca,

            @RestForm("file")
            @NotNull(message = "Arquivo de imagem é obrigatório.")
            FileUpload file) {

        try {
            fileService.salvar(idMarca, file);
            return Response.noContent().build();
        } catch (IOException e) {
            LOG.error("Erro de I/O no upload de imagem da marca " + idMarca, e);
            return Response.status(Status.CONFLICT).entity("Erro ao processar arquivo.").build();
        }
    }

    /**
     * Remove uma imagem de marca pelo FID.
     * DELETE /marcas/image/{fid}
     */
    @DELETE
    @Path("/image/{fid}")
    @RolesAllowed("ADM")
    public Response removerImagem(@PathParam("fid") String fid) {
        fileService.remover(fid);
        return Response.noContent().build();
    }
}
