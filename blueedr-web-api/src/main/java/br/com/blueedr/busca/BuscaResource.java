package br.com.blueedr.busca;

import java.util.List;

import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/buscar")
public class BuscaResource {
  
  private BuscaService buscaService = new BuscaService();
  
  @GET 
  @Produces(MediaType.APPLICATION_JSON)
  public Response recuperar() {
    List<Busca> listaBuscas;
    try {
       listaBuscas = buscaService.listar();
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(listaBuscas, MediaType.APPLICATION_JSON).build();
  }

  @GET
  @Path("{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response recuperar(@PathParam("id") int id) {
    Busca busca;
    try {
      busca = buscaService.recuperar(id);
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(busca, MediaType.APPLICATION_JSON).build();
  }

  @POST
  @Produces(MediaType.APPLICATION_JSON)
  @Consumes(MediaType.APPLICATION_JSON)
  public Response criar(Busca busca) {
    long id;
    try {
      id = buscaService.criar(busca);
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(id, MediaType.APPLICATION_JSON).build();
  }

  @PUT
  @Produces(MediaType.APPLICATION_JSON)
  @Consumes(MediaType.APPLICATION_JSON)
  public Response atualizar(Busca busca) {
    //long id;
    try {
      busca = buscaService.atualizar(busca);
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(busca, MediaType.APPLICATION_JSON).build();
  }
    
  @DELETE
  @Path("{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response deletar(@PathParam("id") long id) {
    try {
      buscaService.deletar(id);
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.noContent().build();
  }
 
}