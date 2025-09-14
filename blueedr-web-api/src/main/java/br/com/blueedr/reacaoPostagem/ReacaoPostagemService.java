package br.com.blueedr.reacaoPostagem;

import java.util.List;
import java.util.Optional;

public class ReacaoPostagemService {
    
    private ReacaoPostagemRepository reacaoPostagemRepo = new ReacaoPostagemRepositoryJPA();

    public long criar(ReacaoPostagem reacaoPostagem) throws Exception {
        long id;

        if(reacaoPostagem.getUsuario_id() <= 0) {
            throw new IdUsuarioInvalidoException();
      
        } else if(reacaoPostagem.getPostagem_id() <= 0) {
            throw new IdPostagemInvalidoException();
       
        } else if(!reacaoPostagem.ehTipoValido()) {
            throw new TipoReacaoInvalidoException();

        } else {
            reacaoPostagemRepo.save(reacaoPostagem);
            id = reacaoPostagem.getId();
        }
        return id;
    }


    public ReacaoPostagem recuperar (long id) throws Exception {
        return reacaoPostagemRepo.getById(id)
        .orElseThrow(() -> new ReacaoPostagemNaoExisteException());
    }

    public List<ReacaoPostagem> listar() throws Exception {
        return reacaoPostagemRepo.findAll();
    }

    public ReacaoPostagem atualizar(ReacaoPostagem reacaoPostagem) throws Exception {
        return reacaoPostagemRepo.getById(reacaoPostagem.getId()).map(u -> {
            u.setUsuario_id(reacaoPostagem.getUsuario_id());
            u.setPostagem_id(reacaoPostagem.getPostagem_id());
            u.setTipoReacao(reacaoPostagem.getTipoReacao());
            reacaoPostagemRepo.update(u);
            return u;
        }).orElseThrow(() -> new ReacaoPostagemNaoExisteException());
    }

    public void deletar(long id) throws Exception {
        Optional<ReacaoPostagem> reacaoPostagem = reacaoPostagemRepo.getById(id);
        if(reacaoPostagem.isPresent()) {
            reacaoPostagemRepo.delete(reacaoPostagem.get().getId());
        } else {
            throw new ReacaoPostagemNaoExisteException();
        }
    }

}
