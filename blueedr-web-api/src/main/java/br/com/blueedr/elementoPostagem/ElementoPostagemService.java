package br.com.blueedr.elementoPostagem;

import java.util.List;
import java.util.Optional;

public class ElementoPostagemService {
    
    private ElementoPostagemRepository elementoPostagemrepo = new ElementoPostagemRepositoryJPA();

    public long criar(ElementoPostagem elementoPostagem) throws Exception {
        long id;
        //if (elementoPostagem.getPostagem().getId() <= 0) {
        if (elementoPostagem.getPostagem_id() <= 0) {
            throw new IdPostagemInvalidoException();

        //} else if (elementoPostagem.getCategoria().getId() <= 0) {
        } else if (elementoPostagem.getCategoria_id() <= 0) {
            throw new IdCategoriaInvalidoException();

        } else if (elementoPostagem.getInformacao().equals("")) {
            throw new InformacaoInvalidaException();

        } else {
            elementoPostagemrepo.save(elementoPostagem);
            id = elementoPostagem.getId();
        }      
        return id;
    }

    public ElementoPostagem recuperar (long id) throws Exception {
        return elementoPostagemrepo.getById(id)
        .orElseThrow(() -> new ElementoPostagemNaoExisteException());
    }

    public List<ElementoPostagem> listar() throws Exception {
        return elementoPostagemrepo.findAll();
    }

    public List<ElementoPostagem> listarPorPostagem(long postagem_id) throws Exception {
        return elementoPostagemrepo.findByPostagem(postagem_id);
    }

    public ElementoPostagem atualizar(ElementoPostagem elementoPostagem) throws Exception {
        return elementoPostagemrepo.getById(elementoPostagem.getId()).map(u -> {
            //u.setPostagem(elementoPostagem.getPostagem());
            //u.setCategoria(elementoPostagem.getCategoria());
            u.setCategoria_id(elementoPostagem.getCategoria_id());
            u.setInformacao(elementoPostagem.getInformacao());
            elementoPostagemrepo.update(u);
            return u;
        }).orElseThrow(() -> new ElementoPostagemNaoExisteException());
    }

    public void deletar(long id) throws Exception {
        Optional<ElementoPostagem> elementoPostagem = elementoPostagemrepo.getById(id);
        if(elementoPostagem.isPresent()) {
            elementoPostagemrepo.delete(elementoPostagem.get().getId());
        } else {
            throw new ElementoPostagemNaoExisteException();
        }
    }

}
