package br.com.blueedr.mensagem;

import java.util.List;
import java.util.Optional;

public interface MensagemRepository {
    
    Optional<Mensagem> getById(Long id);
	Mensagem save(Mensagem mensagem);
	Mensagem update(Mensagem mensagem);
	void delete(Long id);
	List<Mensagem> findAll();

}
