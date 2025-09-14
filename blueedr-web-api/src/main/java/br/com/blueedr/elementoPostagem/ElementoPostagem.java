package br.com.blueedr.elementoPostagem;

import java.io.Serializable;

//import br.com.blueedr.categoria.Categoria;
//import br.com.blueedr.postagem.Postagem;
import jakarta.persistence.Entity;
//import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_elemento_postagem")
public class ElementoPostagem implements Serializable {

  public final static int CATEGORIA_TEXTO  = 1;
  public final static int CATEGORIA_IMAGEM = 2;
  public final static int CATEGORIA_VIDEO  = 3;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;
  private long postagem_id;
  private long categoria_id;
  private String informacao;
  
  //@ManyToOne(fetch = FetchType.LAZY, optional = false)
  //@JoinColumn(name = "postagem_id", nullable = false)
  //private Postagem postagem;
  
  //@ManyToOne
  //private Categoria categoria;
  
  public ElementoPostagem () {}
  
  public ElementoPostagem (long id, long postagem_id, long categoria_id, String informacao) {
  //public ElementoPostagem (long id, String informacao) {
    this.id = id;
    this.postagem_id = postagem_id;
    this.categoria_id = categoria_id;
    this.informacao = informacao;
  }
  
  public long getId() {
    return id;
  }
  
  public void setId(long id) {
    this.id = id;
  }
  
  public long getPostagem_id() {
    return postagem_id;
  }
  
  public void setPostagem_id(long postagem_id) {
    this.postagem_id = postagem_id;
  }
  
  public long getCategoria_id() {
    return categoria_id;
  }
  
  public void setCategoria_id(long categoria_id) {
    this.categoria_id = categoria_id;
  }

  /*public Postagem getPostagem() {
    return postagem;
  }
  
  public void setPostagem(Postagem postagem) {
    this.postagem = postagem;
  }
  
  public Categoria getCategoria() {
    return categoria;
  }
  
  public void setCategoria(Categoria categoria) {
    this.categoria = categoria;
  }*/
  
  public String getInformacao() {
    return informacao;
  }
  
  public void setInformacao(String informacao) {
    this.informacao = informacao;
  }

  @Override
  public String toString() {
    return "ElementoPostagem [id=" + id + ", postagem_id=" + postagem_id + ", categoria_id=" + categoria_id + ", informacao=" + informacao + "]";
    //return "ElementoPostagem [id=" + id + ", informacao=" + informacao + "]";
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + (int) (id ^ (id >>> 32));
    result = prime * result + (int) (postagem_id ^ (postagem_id >>> 32));
    result = prime * result + (int) (categoria_id ^ (categoria_id >>> 32));
    result = prime * result + ((informacao == null) ? 0 : informacao.hashCode());
    return result;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;
    if (obj == null)
      return false;
    if (getClass() != obj.getClass())
      return false;
    ElementoPostagem other = (ElementoPostagem) obj;
    if (id != other.id)
      return false;
    if (postagem_id != other.postagem_id)
        return false;
    if (categoria_id != other.categoria_id)
        return false;
    if (informacao == null) {
      if (other.informacao != null)
        return false;
    } else if (!informacao.equals(other.informacao))
      return false;
    return true;
  }

}
