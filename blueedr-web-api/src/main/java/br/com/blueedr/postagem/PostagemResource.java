package br.com.blueedr.postagem;

import java.util.Calendar;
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

//import br.com.blueedr.elementoPostagem.ElementoPostagem;
//import br.com.blueedr.elementoPostagem.ElementoPostagemService;

@Path("/postagens")
public class PostagemResource {
  
  private PostagemService postagemService = new PostagemService();
  //private ElementoPostagemService elementoPostagemService = new ElementoPostagemService();

  @GET 
  @Produces(MediaType.APPLICATION_JSON)
  public Response recuperar() {
    List<Postagem> listaPostagens;
    try {
       listaPostagens = postagemService.listar();
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(listaPostagens, MediaType.APPLICATION_JSON).build();
  }

  @GET
  @Path("{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response recuperar(@PathParam("id") int id) {
    Postagem postagem;
    try {
       postagem = postagemService.recuperar(id);
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(postagem, MediaType.APPLICATION_JSON).build();
  }

  @POST
  @Produces(MediaType.APPLICATION_JSON)
  @Consumes(MediaType.APPLICATION_JSON)
  public Response criar(Postagem postagem) {
    long id;
    try {
      System.out.println("postagem.descrição: " + postagem.getDescricao());
      //System.out.println("postagem.usuario_id: " + postagem.getUsuario().getId());

      postagem.setStatus( Postagem.STATUS_PUBLICADO );
      postagem.setData_publicacao( Calendar.getInstance().getTime() );
      System.out.println("postagem.data_publicacao: " + postagem.getData_publicacao());

      id = postagemService.criar(postagem);

      /*ElementoPostagem elementoPostagem = new ElementoPostagem(0, id, ElementoPostagem.CATEGORIA_IMAGEM, postagem.arquivo);
      elementoPostagemService.criar(elementoPostagem);*/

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
  public Response atualizar(Postagem postagem) {
    //long id;
    try {
      postagem = postagemService.atualizar(postagem);
    } catch (Exception e) {
      return Response
            .status(Response.Status.INTERNAL_SERVER_ERROR)
            .entity(e.getMessage())
            .type("text/plain")
            .build();
    }
    return Response.ok(postagem, MediaType.APPLICATION_JSON).build();
  }
    
  @DELETE
  @Path("{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response deletar(@PathParam("id") long id) {
    try {
      postagemService.deletar(id);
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