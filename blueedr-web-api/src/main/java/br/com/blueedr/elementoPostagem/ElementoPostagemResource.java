package br.com.blueedr.elementoPostagem;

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

@Path("/elementos-da-postagem")
public class ElementoPostagemResource {
  
  private ElementoPostagemService elementoPostagemService = new ElementoPostagemService();
  
  @GET 
  @Produces(MediaType.APPLICATION_JSON)
  public Response recuperar() {
    List<ElementoPostagem> listaElementosPostagem;
    try {
       listaElementosPostagem = elementoPostagemService.listar();
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(listaElementosPostagem, MediaType.APPLICATION_JSON).build();
  }

  @GET
  @Path("{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response recuperar(@PathParam("id") int id) {
    ElementoPostagem elementoPostagem;
    try {
      elementoPostagem = elementoPostagemService.recuperar(id);
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(elementoPostagem, MediaType.APPLICATION_JSON).build();
  }

  @GET
  @Path("/postagem/{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response recuperarPorPostagem(@PathParam("id") int id) {
    List<ElementoPostagem> listaElementosPostagem;
    try {
       listaElementosPostagem = elementoPostagemService.listarPorPostagem(id);
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(listaElementosPostagem, MediaType.APPLICATION_JSON).build();
  }

  @POST
  @Produces(MediaType.APPLICATION_JSON)
  @Consumes(MediaType.APPLICATION_JSON)
  public Response criar(ElementoPostagem elementoPostagem) {
    long id;
    try {
      id = elementoPostagemService.criar(elementoPostagem);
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
  public Response atualizar(ElementoPostagem elementoPostagem) {
    //long id;
    try {
      elementoPostagem = elementoPostagemService.atualizar(elementoPostagem);
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(elementoPostagem, MediaType.APPLICATION_JSON).build();
  }
    
  @DELETE
  @Path("{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response deletar(@PathParam("id") long id) {
    try {
      elementoPostagemService.deletar(id);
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