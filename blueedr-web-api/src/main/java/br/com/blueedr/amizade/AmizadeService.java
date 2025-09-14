package br.com.blueedr.amizade;

import java.util.List;
import java.util.Optional;

public class AmizadeService {
    
    private AmizadeRepository amizaderepo = new AmizadeRepositoryJPA();

    public long criar(Amizade amizade) throws Exception {
        long id;
        //Exceções
        if (amizade.getUsuarioOrigem_id() <= 0) {
            throw new IdUsuarioOrigemInvalidoException();

        } else if (amizade.getUsuarioDestino_id() <= 0) {
            throw new IdUsuarioDestinoInvalidoException();

        } else if (amizade.getUsuarioOrigem_id() == amizade.getUsuarioDestino_id()) {
            throw new MesmoIdInvalidoException();
            
        } else if (amizade.getStatusModeracao() != Amizade.STATUS_PENDENTE) {
            throw new StatusModeracaoInvalidoException();

        } else {
            amizaderepo.save(amizade);
            id = amizade.getId();
        }
        return id;
    }

    public Amizade recuperar (long id) throws Exception {
        return amizaderepo.getById(id)
        .orElseThrow(() -> new AmizadeNaoExisteException());
    }

    public List<Amizade> listar() throws Exception {
        return amizaderepo.findAll();
    }

    public Amizade atualizar(Amizade amizade) throws Exception {
        return amizaderepo.getById(amizade.getId()).map(u -> {
            u.setUsuarioOrigem_id(amizade.getUsuarioOrigem_id());
            u.setUsuarioDestino_id(amizade.getUsuarioDestino_id());
            u.setStatusModeracao(amizade.getStatusModeracao());
            amizaderepo.update(u);
            return u;
        }).orElseThrow(() -> new AmizadeNaoExisteException());
    }

    public void deletar(long id) throws Exception {
        Optional<Amizade> amizade = amizaderepo.getById(id);
        if(amizade.isPresent()) {
            amizaderepo.delete(amizade.get().getId());
        } else {
            throw new AmizadeNaoExisteException();
        }
    }

}
