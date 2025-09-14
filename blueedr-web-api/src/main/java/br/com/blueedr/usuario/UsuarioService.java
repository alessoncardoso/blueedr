package br.com.blueedr.usuario;

import java.util.List;
import java.util.Optional;

public class UsuarioService {
    
    private UsuarioRepository usuariorepo = new UsuarioRepositoryJPA();


    public long criar(Usuario usuario) throws Exception {
        long id;
        if (usuariorepo.getByEmail(usuario.getEmail()).size() > 0) {
             //Irá verificar se email existe no BD
            throw new EmailInvalidoException();
        } else if (!usuario.emailValido()) {
            //Email inválido
            throw new EmailInvalidoException();
        } else if (usuario.getNome().length() < 5 || usuario.getNome().length() > 45) {
            //Nome inválido
            throw new NomeInvalidoException();
        } else if (usuario.getSenha().length() < 8 || usuario.getSenha().length() > 32) {
            //Senha inválido
            throw new SenhaInvalidaException();
        } else {
            //Email válido
            usuariorepo.save(usuario);
            id = usuario.getId();
        }
        return id;
    }

    public Usuario recuperar (Usuario usuario) throws Exception {
        List<Usuario> usuarios = usuariorepo.getByEmail(usuario.getEmail());
        if (usuarios.size() == 0) {
            throw new UsuarioNaoExisteException();
        } else if ( !usuario.getSenha().equals( usuarios.get(0).getSenha() ) ) {
            throw new SenhaInvalidaException();
        } else {
            return usuarios.get(0);
        }
    }

    public Usuario recuperar (long id) throws Exception {
        return usuariorepo.getById(id)
        .orElseThrow(() -> new UsuarioNaoExisteException());
    }

    public List<Usuario> listar() throws Exception {
        return usuariorepo.findAll();
    }

    /*public Usuario atualizar(Usuario usuario) throws Exception {
        return usuariorepo.getById(usuario.getId()).map(u -> {
            u.setNome(usuario.getNome());
            u.setEmail(usuario.getEmail());
            u.setSenha(usuario.getSenha());
            u.setImg_user(usuario.getImg_user());
            u.setImg_capa(usuario.getImg_capa());
            u.setData_criacao(usuario.getData_criacao());
            u.setStatus(usuario.getStatus());
            usuariorepo.(u);
            return u;
        }).orElseThrow(() -> new UsuarioNaoExisteException());
    }*/

    public void deletar(long id) throws Exception {
        Optional<Usuario> usuario = usuariorepo.getById(id);
        if(usuario.isPresent()) {
            usuariorepo.delete(usuario.get().getId());
        } else {
            throw new UsuarioNaoExisteException();
        }
    }

}
