package br.com.blueedr.busca;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_busca")
public class Busca implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;
  private int usuario_id;
  private String palavra_chave;
  
  public Busca () {}
  
  public Busca (long id, int usuario_id, String palavra_chave ) {
    this.id = id;
    this.usuario_id = usuario_id;
    this.palavra_chave = palavra_chave;
  }
  
  public long getId() {
    return id;
  }
  
  public void setId(long id) {
    this.id = id;
  }

  public int getIdUsuario() {
    return usuario_id;
  }
  
  public void setUsuario_id(int usuario_id) {
    this.usuario_id = usuario_id;
  }
  
  public String getPalavraChave() {
    return palavra_chave;
  }
  
  public void setPalavraChave(String palavra_chave) {
    this.palavra_chave = palavra_chave;
  }
  

  @Override
  public String toString() {
    return "Categoria [id=" + id + ", usuario_id=" + usuario_id + ", palavraChave=" + palavra_chave + "]";
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + (int) (id ^ (id >>> 32));
    result = prime * result + (usuario_id);
    result = prime * result + ((palavra_chave == null) ? 0 : palavra_chave.hashCode());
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
    Busca other = (Busca) obj;
    if (id != other.id)
      return false;
    if (usuario_id != other.usuario_id)
        return false;
    if (palavra_chave == null) {
      if (other.palavra_chave != null)
        return false;
    } else if (!palavra_chave.equals(other.palavra_chave))
      return false;
    return true;
  }

}
