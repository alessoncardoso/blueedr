package br.com.blueedr.postagem;

import java.util.List;
import java.util.Optional;

public class PostagemService {
    
    private PostagemRepository postagemrepo = new PostagemRepositoryJPA();

    public long criar(Postagem postagem) throws Exception {
        long id;
        //if(postagem.getUsuario_id() <= 0) {
        if(postagem.getUsuario() == null || postagem.getUsuario().getId() <= 0) {
            throw new IdUsuarioInvalidoException();

        } else if(postagem.getDescricao().equals("")) {
            throw new DescricaoInvalidoException();

        } else if(postagem.getStatus() < Postagem.STATUS_REJEITADO || postagem.getStatus() > Postagem.STATUS_PUBLICADO) {
            throw new StatusInvalidoException();

        } else {
            postagemrepo.save(postagem);
            id = postagem.getId();
        }
        return id;
    }

    public Postagem recuperar (long id) throws Exception {
        return postagemrepo.getById(id)
        .orElseThrow(() -> new PostagemNaoExisteException());
    }

    public List<Postagem> listar() throws Exception {
        return postagemrepo.findAll();
    }

    public Postagem atualizar(Postagem postagem) throws Exception {
        return postagemrepo.getById(postagem.getId()).map(u -> {
            //u.setUsuario_id(postagem.getUsuario_id());
            u.setDescricao(postagem.getDescricao());
            u.setData_publicacao(postagem.getData_publicacao());
            u.setStatus(postagem.getStatus());
            postagemrepo.update(u);
            return u;
        }).orElseThrow(() -> new PostagemNaoExisteException());
    }

    public void deletar(long id) throws Exception {
        Optional<Postagem> postagem = postagemrepo.getById(id);
        if(postagem.isPresent()) {
            postagemrepo.delete(postagem.get().getId());
        } else {
            throw new PostagemNaoExisteException();
        }
    }

}
