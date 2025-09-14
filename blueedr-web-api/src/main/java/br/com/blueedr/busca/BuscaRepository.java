package br.com.blueedr.busca;

import java.util.List;
import java.util.Optional;

public interface BuscaRepository {
    
    Optional<Busca> getById(Long id);
	Busca save(Busca busca);
	Busca update(Busca busca);
	void delete(Long id);
	List<Busca> findAll();

}
