package br.com.blueedr.elementoPostagem;

import java.util.List;
import java.util.Optional;

public interface ElementoPostagemRepository {
    
    Optional<ElementoPostagem> getById(Long id);
	ElementoPostagem save(ElementoPostagem elementoPostagem);
	ElementoPostagem update(ElementoPostagem elementoPostagem);
	void delete(Long id);
	List<ElementoPostagem> findAll();
	List<ElementoPostagem> findByPostagem(long postagem_id);

}
