package br.com.blueedr.usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository {
  
    Optional<Usuario> getById(Long id);
    List<Usuario> getByEmail(String email);
	Usuario save(Usuario usuario);
	Usuario update(Usuario usuario);
	void delete(Long id);
	List<Usuario> findAll();

}
