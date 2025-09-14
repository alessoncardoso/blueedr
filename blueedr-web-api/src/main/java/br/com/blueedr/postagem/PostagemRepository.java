package br.com.blueedr.postagem;

import java.util.List;
import java.util.Optional;

public interface PostagemRepository {
    
    Optional<Postagem> getById(Long id);
	Postagem save(Postagem postagem);
	Postagem update(Postagem postagen);
	void delete(Long id);
	List<Postagem> findAll();

}
