package br.com.blueedr.busca;

import java.util.List;
import java.util.Optional;

public class BuscaService {
    
    private BuscaRepository buscarepo = new BuscaRepositoryJPA();

    public long criar(Busca busca) throws Exception {
        long id;
        if (busca.getIdUsuario() <= 0) {
            throw new IdUsuarioInvalidoException();

        } else if (busca.getPalavraChave().equals("")) {
            throw new PalavraChaveInvalidoException();

        } else {
            buscarepo.save(busca);
            id = busca.getId();
        }
        return id;
    }

    public Busca recuperar(long id) throws Exception {
        return buscarepo.getById(id)
        .orElseThrow(() -> new BuscaNaoExisteException());
    }

    public List<Busca> listar() throws Exception {
        return buscarepo.findAll();
    }

    public Busca atualizar(Busca busca) throws Exception {
        return buscarepo.getById(busca.getId()).map(u -> {
            u.setUsuario_id(busca.getIdUsuario());
            u.setPalavraChave(busca.getPalavraChave());
            buscarepo.update(u);
            return u;
        }).orElseThrow(() -> new BuscaNaoExisteException());
    }

    public void deletar(long id) throws Exception {
        Optional<Busca> busca = buscarepo.getById(id);
        if(busca.isPresent()) {
            buscarepo.delete(busca.get().getId());
        } else {
            throw new BuscaNaoExisteException();
        }
    }

}
