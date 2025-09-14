package br.com.blueedr.mensagem;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_mensagem")
public class Mensagem implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;
  private int usuarioEmissor_id;
  private int usuarioReceptor_id;
  private int mensagemOrigem_id;
  private String texto;
  private Date data_enviada;
  private int status;

  public static final int STATUS_ENVIADA = 1;

  public static final int STATUS_AGUARDANDO = 0;

  public static final int STATUS_ERRO = -1;

  public Mensagem () {}
  
  public Mensagem (long id, int usuarioEmissor_id, int usuarioReceptor_id, int mensagemOrigem_id,String texto, Date data_enviada, int status) {
    this.id = id;
    this.usuarioEmissor_id = usuarioEmissor_id;
    this.usuarioReceptor_id = usuarioReceptor_id;
    this.mensagemOrigem_id = mensagemOrigem_id;
    this.texto = texto;
    this.data_enviada = data_enviada;
    this.status = status;
  }
  
  public long getId() {
    return id;
  }
  
  public void setId(long id) {
    this.id = id;
  }
  
  public int getUsuarioEmissor_id() {
    return usuarioEmissor_id;
  }
  
  public void setUsuarioEmissor_id(int usuarioEmissor_id) {
    this.usuarioEmissor_id = usuarioEmissor_id;
  }

  public int getUsuarioReceptor_id() {
    return usuarioReceptor_id;
  }
  
  public void setUsuarioReceptor_id(int usuarioReceptor_id) {
    this.usuarioReceptor_id = usuarioReceptor_id;
  }

  public int getMensagemOrigem_id() {
    return mensagemOrigem_id;
  }
  
  public void setMensagemOrigem_id(int mensagemOrigem_id) {
    this.mensagemOrigem_id = mensagemOrigem_id;
  }

  public String getTexto() {
    return texto;
  }
  
  public void setTexto(String texto) {
    this.texto = texto;
  }

  public Date getData_enviada() {
    return data_enviada;
  }

  public void setData_enviada(Date data_enviada) {
    this.data_enviada = data_enviada;
  }

  public int getStatus() {
    return status;
  }

  public String getStatusAsString() {
    switch (status) {
      case STATUS_ENVIADA: return "ENVIADA";
      case STATUS_AGUARDANDO: return "AGUARDANDO";
      case STATUS_ERRO: return "ERRO";
      default: return "DESCONHECIDO";
    }
  }
  
  public void setStatus(int status) {
    this.status = status;
  }
  
  @Override
  public String toString() {
    return "Mensagem [id=" + id + ", usuarioEmisssor_id=" + usuarioEmissor_id + ", usuarioReceptor_id="
     + usuarioReceptor_id + ", mensagemOrigem_id=" + mensagemOrigem_id + ", texto=" + texto + 
     ", data_enviada=" + data_enviada + ", status=" + status + "]";
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + (int) (id ^ (id >>> 32));
    result = prime * result + (usuarioEmissor_id);
    result = prime * result + (usuarioReceptor_id);
    result = prime * result + (mensagemOrigem_id);
    result = prime * result + ((texto == null) ? 0 : texto.hashCode());
    result = prime * result + ((data_enviada == null) ? 0 : data_enviada.hashCode());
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
    Mensagem other = (Mensagem) obj;
    if (id != other.id)
      return false;
    if (usuarioEmissor_id != other.usuarioEmissor_id)
        return false;
    if (usuarioReceptor_id != other.usuarioReceptor_id)
        return false;
    if (mensagemOrigem_id != other.mensagemOrigem_id)
        return false;
    if (texto == null) {
      if (other.texto != null)
        return false;
    } else if (!texto.equals(other.texto))
      return false;
    if (data_enviada == null) {
      if (other.data_enviada != null)
        return false;
    } else if (!data_enviada.equals(other.data_enviada))
      return false;
    if (status != other.status)
        return false;
    return true;
  }

}
