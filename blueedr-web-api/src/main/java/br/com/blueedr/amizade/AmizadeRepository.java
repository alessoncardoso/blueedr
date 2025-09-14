package br.com.blueedr.amizade;

import java.util.List;
import java.util.Optional;

public interface AmizadeRepository {
    
  Optional<Amizade> getById(Long id);
	Amizade save(Amizade Amizade);
	Amizade update(Amizade Amizade);
	void delete(Long id);
	List<Amizade> findAll();

}
