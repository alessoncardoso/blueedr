package br.com.blueedr.usuario;

import java.io.Serializable;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_usuario")
public class Usuario implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;
  private String nome;
  private String email;
  private String senha;
  private String img_user;
  private String img_capa;
  private Date data_criacao;
  private int status;

  public static final int STATUS_ATIVO = 1;

  public static final int STATUS_INATIVO = 0;
  
  public Usuario () {}
  
  public Usuario (long id, String nome, String email, String senha, String img_user, String img_capa, Date data_criacao, int status) {
    this.id = id;
    this.nome = nome;
    this.email = email;
    this.senha = senha;
    this.img_user = img_user;
    this.img_capa = img_capa;
    this.data_criacao = data_criacao;
    this.status = status;
  }
  
  public long getId() {
    return id;
  }
  
  public void setId(long id) {
    this.id = id;
  }
  
  public String getNome() {
    return nome;
  }
  
  public void setNome(String nome) {
    this.nome = nome;
  }
  
  public String getEmail() {
    return email;
  }
  
  public void setEmail(String email) {
    this.email = email;
  }

  public boolean emailValido() {
    String regex = "^[\\w!#$%&'*+/=?`{|}~^-]+(?:\\.[\\w!#$%&'*+/=?`{|}~^-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,6}$";
    Pattern pattern = Pattern.compile(regex);
    Matcher matcher = pattern.matcher(this.email);
    return this.email.length() > 0 && matcher.matches();
  }
  
  public String getSenha() {
    return senha;
  }
  
  public void setSenha(String senha) {
    this.senha = senha;
  }

  public String getImg_user() {
    return img_user;
  }

  public String getImg_capa() {
    return img_capa;
  }

  public void setImg_capa(String img_capa) {
    this.img_capa = img_capa;
  }


  public void setImg_user(String img_user) {
    this.img_user = img_user;
  }

  public Date getData_criacao() {
    return data_criacao;
  }

  public void setData_criacao(Date data_criacao) {
    this.data_criacao = data_criacao;
  }
  
  public int getStatus() {
    return status;
  }

  public String getStatusAsString() {
    switch (status) {
      case STATUS_ATIVO: return "ATIVO";
      case STATUS_INATIVO: return "INATIVO";
      default: return "DESCONHECIDO";
    }
  }
  
  public void setStatus(int status) {
    this.status = status;
  }

  @Override
  public String toString() {
    return "Usuario [id=" + id + ", email=" + email + ", nome=" + nome + 
    ", senha=" + senha + "img_user=" + img_user + "img_capa=" + img_capa + ", data_criacao=" + data_criacao + ", status=" + status + "]";
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((email == null) ? 0 : email.hashCode());
    result = prime * result + (int) (id ^ (id >>> 32));
    result = prime * result + ((nome == null) ? 0 : nome.hashCode());
    result = prime * result + ((senha == null) ? 0 : senha.hashCode());
    result = prime * result + ((img_user == null) ? 0 : img_user.hashCode());
    result = prime * result + ((img_capa == null) ? 0 : img_capa.hashCode());
    result = prime * result + ((data_criacao == null) ? 0 : data_criacao.hashCode());
    result = prime * result + status;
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
    Usuario other = (Usuario) obj;
    if (email == null) {
      if (other.email != null)
        return false;
    } else if (!email.equals(other.email))
      return false;
    if (id != other.id)
      return false;
    if (nome == null) {
      if (other.nome != null)
        return false;
    } else if (!nome.equals(other.nome))
      return false;
    if (senha == null) {
      if (other.senha != null)
        return false;
    } else if (!senha.equals(other.senha))
      return false;
      if (img_user == null) {
        if (other.img_user != null)
          return false;
      } else if (!img_user.equals(other.img_user))
        return false;
        if (nome == null) {
          if (other.nome != null)
            return false;
        } else if (!nome.equals(other.nome))
          return false;
    if (data_criacao == null) {
      if (other.data_criacao != null)
        return false;
    } else if (!data_criacao.equals(other.data_criacao))
      return false;
    if (status != other.status)
      return false;
    return true;
  }


}
