package br.com.blueedr.amizade;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_amizade")
public class Amizade implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;
  private int usuarioOrigem_id;
  private int usuarioDestino_id;
  private int status_moderacao;

  public static final int STATUS_APROVADO = 1;

  public static final int STATUS_PENDENTE = 0;

  public static final int STATUS_REJEITADO = -1;
  
  public Amizade () {}
  
  public Amizade (long id, int usuarioOrigem_id, int usuarioDestino_id, int status_moderacao) {
    this.id = id;
    this.usuarioOrigem_id = usuarioOrigem_id;
    this.usuarioDestino_id = usuarioDestino_id;
    this.status_moderacao = status_moderacao;
  }
  
  public long getId() {
    return id;
  }
  
  public void setId(long id) {
    this.id = id;
  }
  
  public int getUsuarioOrigem_id() {
    return usuarioOrigem_id;
  }
  
  public void setUsuarioOrigem_id(int usuarioOrigem_id) {
    this.usuarioOrigem_id = usuarioOrigem_id;
  }
  
  public int getUsuarioDestino_id() {
    return usuarioDestino_id;
  }
  
  public void setUsuarioDestino_id(int usuarioDestino_id) {
    this.usuarioDestino_id = usuarioDestino_id;
  }
  
  public int getStatusModeracao() {
    return status_moderacao;
  }
  
  public String getStatusAsString() {
    switch (status_moderacao) {
      case STATUS_APROVADO: return "APROVADO";
      case STATUS_PENDENTE: return "PENDENTE";
      case STATUS_REJEITADO: return "REJEITADO";
      default: return "DESCONHECIDO";
    }
  }
  
  public void setStatusModeracao(int status_moderacao) {
    this.status_moderacao = status_moderacao;
  }

  @Override
  public String toString() {
    return "Amizade [id=" + id + ", usuarioOrigem_id=" + usuarioOrigem_id + ", usuarioDestino-id=" + usuarioDestino_id + ", status_moderacao=" + status_moderacao + "]";
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + (int) (id ^ (id >>> 32));
    result = prime * result + (usuarioOrigem_id);
    result = prime * result + (usuarioDestino_id);
    result = prime * result + (status_moderacao);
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
    Amizade other = (Amizade) obj;
    if (id != other.id)
      return false;
    if (usuarioOrigem_id != other.usuarioOrigem_id)
        return false;
    if (usuarioDestino_id != other.usuarioDestino_id)
        return false;
    if (status_moderacao != other.status_moderacao)
        return false;
    return true;
  }

}
