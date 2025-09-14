package br.com.blueedr.reacaoPostagem;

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

@Path("/reacoes-da-postagem")
public class ReacaoPostagemResource {
  
  private ReacaoPostagemService reacaoPostagemService = new ReacaoPostagemService();
  
  @GET 
  @Produces(MediaType.APPLICATION_JSON)
  public Response recuperar() {
    List<ReacaoPostagem> listaReacoesPostagem;
    try {
       listaReacoesPostagem = reacaoPostagemService.listar();
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(listaReacoesPostagem, MediaType.APPLICATION_JSON).build();
  }

  @GET
  @Path("{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response recuperar(@PathParam("id") int id) {
    ReacaoPostagem reacaoPostagem;
    try {
      reacaoPostagem = reacaoPostagemService.recuperar(id);
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(reacaoPostagem, MediaType.APPLICATION_JSON).build();
  }

  @POST
  @Produces(MediaType.APPLICATION_JSON)
  @Consumes(MediaType.APPLICATION_JSON)
  public Response criar(ReacaoPostagem reacaoPostagem) {
    long id;
    try {
      id = reacaoPostagemService.criar(reacaoPostagem);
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
  public Response atualizar(ReacaoPostagem reacaoPostagem) {
    //long id;
    try {
      reacaoPostagem = reacaoPostagemService.atualizar(reacaoPostagem);
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(reacaoPostagem, MediaType.APPLICATION_JSON).build();
  }
    
  @DELETE
  @Path("{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response deletar(@PathParam("id") long id) {
    try {
      reacaoPostagemService.deletar(id);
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