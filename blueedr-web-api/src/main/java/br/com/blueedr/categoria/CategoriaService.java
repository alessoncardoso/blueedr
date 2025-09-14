package br.com.blueedr.categoria;

import java.util.List;
import java.util.Optional;

public class CategoriaService {
    
    private CategoriaRepository categoriarepo = new CategoriaRepositoryJPA();

    public long criar(Categoria categoria) throws Exception {
        long id;
        if (categoria.getNome().length() < 5 || categoria.getNome().length() > 25) {
            //Nome inválido
            throw new NomeInvalidoException();

        } else {
            categoriarepo.save(categoria);
            id = categoria.getId();
        }
        return id;
    }

    public Categoria recuperar(long id) throws Exception {
        return categoriarepo.getById(id)
        .orElseThrow(() -> new CategoriaNaoExisteException());
    }

    public List<Categoria> listar() throws Exception {
        return categoriarepo.findAll();
    }

    public Categoria atualizar(Categoria categoria) throws Exception {
        return categoriarepo.getById(categoria.getId()).map(u -> {
            u.setNome(categoria.getNome());
            categoriarepo.update(u);
            return u;
        }).orElseThrow(() -> new CategoriaNaoExisteException());
    }

    public void deletar(long id) throws Exception {
        Optional<Categoria> categoria = categoriarepo.getById(id);
        if(categoria.isPresent()) {
            categoriarepo.delete(categoria.get().getId());
        } else {
            throw new CategoriaNaoExisteException();
        }
    }

}
