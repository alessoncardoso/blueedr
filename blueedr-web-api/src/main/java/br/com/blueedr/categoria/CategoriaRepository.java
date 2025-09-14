package br.com.blueedr.categoria;

import java.util.List;
import java.util.Optional;

public interface CategoriaRepository {
    
    Optional<Categoria> getById(Long id);
	Categoria save(Categoria categoria);
	Categoria update(Categoria categoria);
	void delete(Long id);
	List<Categoria> findAll();

}
