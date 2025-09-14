package br.com.blueedr.reacaoPostagem;

import java.util.List;
import java.util.Optional;

public interface ReacaoPostagemRepository {
    
    Optional<ReacaoPostagem> getById(Long id);
	ReacaoPostagem save(ReacaoPostagem reacaoPostagem);
	ReacaoPostagem update(ReacaoPostagem reacaoPostagem);
	void delete(Long id);
	List<ReacaoPostagem> findAll();

}
