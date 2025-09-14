package br.com.blueedr.postagem;

import java.io.Serializable;
//import java.util.List;
import java.util.Date;

//import br.com.blueedr.elementoPostagem.ElementoPostagem;
import br.com.blueedr.usuario.Usuario;
//import jakarta.persistence.CascadeType;
//import jakarta.persistence.Column;
import jakarta.persistence.Entity;
//import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
//import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_postagem")
public class Postagem implements Serializable {

  public static final int STATUS_PUBLICADO = 1;
  public static final int STATUS_AGUARDANDO = 0;
  public static final int STATUS_REJEITADO = -1;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;
  //@Column(insertable = false, updatable = false)
  //private long usuario_id;
  private String descricao;
  private Date data_publicacao;
  private int status;

  //@Column(insertable = false, updatable = false)
  //public String nomeUsuario;

  @ManyToOne
  private Usuario usuario;
  
  //@OneToMany(mappedBy = "postagem", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
  //private List<ElementoPostagem> elementos;
  
  public Postagem () {}
  
  //public Postagem (long id, long usuario_id, String descricao, Date data_publicacao, int status) {
  public Postagem (long id, String descricao, Date data_publicacao, int status) {
    this.id = id;
    //this.usuario_id = usuario_id;
    this.descricao = descricao;
    this.data_publicacao = data_publicacao;
    this.status = status;
  }
  
  public long getId() {
    return id;
  }
  
  public void setId(long id) {
    this.id = id;
  }
  
  /*public long getUsuario_id() {
    return usuario_id;
  }
  
  public void setUsuario_id(long usuario_id) {
    this.usuario_id = usuario_id;
  }*/
  
  public String getDescricao() {
    return descricao;
  }
  
  public void setDescricao(String descricao) {
    this.descricao = descricao;
  }
  
  public Date getData_publicacao() {
    return data_publicacao;
  }

  public void setData_publicacao(Date data_publicacao) {
    this.data_publicacao = data_publicacao;
  }

  /*public String getArquivo() {
    return arquivo;
  }

  public void setArquivo(String arquivo) {
    this.arquivo = arquivo;
  }*/

  public int getStatus() {
    return status;
  }
  
  public String getStatusAsString() {
    switch (status) {
      case STATUS_PUBLICADO: return "PUBLICADO";
      case STATUS_AGUARDANDO: return "AGUARDANDO";
      case STATUS_REJEITADO: return "REJEITADO";
      default: return "DESCONHECIDO";
    }
  }
  
  public void setStatus(int status) {
    this.status = status;
  }

  public Usuario getUsuario() {
    return usuario;
  }

  public void setUsuario(Usuario usuario) {
    this.usuario = usuario;
  }

  /*public List<ElementoPostagem> getElementos() {
    return elementos;
  }

  public void setElementos(List<ElementoPostagem> elementos) {
    this.elementos = elementos;
  }*/

  @Override
  public String toString() {
    //return "Postagem [id=" + id + ", idUsuario=" + usuario_id + ", descricao=" + descricao + ", data_criacao=" + data_publicacao + ", status=" + status + "]";
    return "Postagem [id=" + id + ", descricao=" + descricao + ", data_criacao=" + data_publicacao + ", status=" + status + "]";
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + (int) (id ^ (id >>> 32));
    //result = prime * result + (int) (usuario_id ^ (usuario_id >>> 32));
    result = prime * result + ((descricao == null) ? 0 : descricao.hashCode());
    result = prime * result + ((data_publicacao == null) ? 0 : data_publicacao.hashCode());
    result = prime * result + (status);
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
    Postagem other = (Postagem) obj;
    if (id != other.id)
      return false;
    //if (usuario_id != other.usuario_id)
    //  return false;
    if (descricao == null) {
      if (other.descricao != null)
        return false;
    } else if (!descricao.equals(other.descricao))
      return false;
    if (data_publicacao == null) {
      if (other.data_publicacao != null)
        return false;
    } else if (!data_publicacao.equals(other.data_publicacao))
      return false;
    if (status != other.status)
        return false;
    return true;
  }

}
