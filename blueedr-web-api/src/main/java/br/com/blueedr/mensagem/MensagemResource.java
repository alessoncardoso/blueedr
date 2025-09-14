package br.com.blueedr.mensagem;

import java.util.Date;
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

@Path("/chat")
public class MensagemResource {
  
  private MensagemService mensagemService = new MensagemService();
  
  @GET 
  @Produces(MediaType.APPLICATION_JSON)
  public Response recuperar() {
    List<Mensagem> listaMensagens;
    try {
       listaMensagens = mensagemService.listar();
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(listaMensagens, MediaType.APPLICATION_JSON).build();
  }

  @GET
  @Path("{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response recuperar(@PathParam("id") int id) {
    Mensagem mensagem;
    try {
       mensagem = mensagemService.recuperar(id);
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(mensagem, MediaType.APPLICATION_JSON).build();
  }

  @POST
  @Produces(MediaType.APPLICATION_JSON)
  @Consumes(MediaType.APPLICATION_JSON)
  public Response criar(Mensagem mensagem) {
    long id;
    try {
      mensagem.setData_enviada(new Date());
      id = mensagemService.criar(mensagem);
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
  public Response atualizar(Mensagem mensagem) {
    //long id;
    try {
      mensagem = mensagemService.atualizar(mensagem);
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(mensagem, MediaType.APPLICATION_JSON).build();
  }
    
  @DELETE
  @Path("{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response deletar(@PathParam("id") long id) {
    try {
      mensagemService.deletar(id);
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