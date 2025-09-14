package br.com.blueedr.reacaoPostagem;

import java.io.Serializable;
import java.util.Arrays;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_reacao_postagem")
public class ReacaoPostagem implements Serializable {


  public static final int TIPO_LIKE    = 1;
  public static final int TIPO_DISLIKE = 2;
  public static final int TIPO_HAPPY   = 3;
  public static final int TIPO_ANGRY   = 4;
  public static final int TIPO_HEART   = 5;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;
  private int usuario_id;
  private int postagem_id;
  private int tipo_reacao;
  
  public ReacaoPostagem () {}
  
  public ReacaoPostagem (long id, int usuario_id, int postagem_id, int tipo_reacao) {
    this.id = id;
    this.usuario_id = usuario_id;
    this.postagem_id = postagem_id;
    this.tipo_reacao = tipo_reacao;
  }

  public boolean ehTipoValido() {
    Integer[] validos = {TIPO_LIKE, TIPO_DISLIKE, TIPO_HAPPY, TIPO_ANGRY, TIPO_HEART};
    return (Arrays.asList(validos).indexOf(tipo_reacao) > -1);

    //Outra forma de fazer a mesma verificação:
    /*switch (tipo_reacao) {
      case TIPO_LIKE:
      case TIPO_DISLIKE:
      case TIPO_HAPPY:
      case TIPO_ANGRY:
      case TIPO_APPLAUSE:
        return true;
      default:
        return false;
    }*/
  }
  
  public long getId() {
    return id;
  }
  
  public void setId(long id) {
    this.id = id;
  }
  
  public int getUsuario_id() {
    return usuario_id;
  }
  
  public void setUsuario_id(int usuario_id) {
    this.usuario_id = usuario_id;
  }
  
  public int getPostagem_id() {
    return postagem_id;
  }
  
  public void setPostagem_id(int postagem_id) {
    this.postagem_id = postagem_id;
  }
  
  public int getTipoReacao() {
    return tipo_reacao;
  }
  
  public void setTipoReacao(int tipo_reacao) {
    this.tipo_reacao = tipo_reacao;
  }

  @Override
  public String toString() {
    return "Reacao Postagem [id=" + id + ", usuario_id=" + usuario_id + ", postagem-id=" + postagem_id + ", tipo reacao=" + tipo_reacao + "]";
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + (int) (id ^ (id >>> 32));
    result = prime * result + (usuario_id);
    result = prime * result + (postagem_id);
    result = prime * result + (tipo_reacao);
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
    ReacaoPostagem other = (ReacaoPostagem) obj;
    if (id != other.id)
      return false;
    if (usuario_id != other.usuario_id)
        return false;
    if (usuario_id != other.usuario_id)
        return false;
    if (tipo_reacao != other.tipo_reacao)
        return false;
    return true;
  }

}
