package br.com.blueedr.config;

import javax.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;

import br.com.blueedr.amizade.AmizadeResource;
import br.com.blueedr.busca.BuscaResource;
import br.com.blueedr.categoria.CategoriaResource;
import br.com.blueedr.elementoPostagem.ElementoPostagemResource;
import br.com.blueedr.mensagem.MensagemResource;
import br.com.blueedr.postagem.PostagemResource;
import br.com.blueedr.reacaoPostagem.ReacaoPostagemResource;
import br.com.blueedr.usuario.UsuarioResource;

@ApplicationPath("/")
public class BlueedrResourceConfig extends ResourceConfig {
  
  public BlueedrResourceConfig() {
    register(AmizadeResource.class);
    register(BuscaResource.class);
    register(CategoriaResource.class);
    register(ElementoPostagemResource.class);
    register(MensagemResource.class);
    register(PostagemResource.class);
    register(ReacaoPostagemResource.class);
    register(UsuarioResource.class);
    
  }
  
}