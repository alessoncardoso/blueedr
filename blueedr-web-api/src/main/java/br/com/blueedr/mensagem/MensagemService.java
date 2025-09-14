package br.com.blueedr.mensagem;

import java.util.List;
import java.util.Optional;

public class MensagemService {
    
    private MensagemRepository mensagemrepo = new MensagemRepositoryJPA();

    public long criar(Mensagem mensagem) throws Exception {
        long id;
        if (mensagem.getUsuarioEmissor_id() <= 0) {
            throw new IdUsuarioEmissorInvalidoException();

        } else if (mensagem.getUsuarioReceptor_id() <= 0) {
            throw new IdUsuarioReceptorInvalidoException();

        } else if (mensagem.getUsuarioEmissor_id() == mensagem.getUsuarioReceptor_id()) {
            throw new MesmoIdInvalidoException();
            
        } else if (mensagem.getStatus() != Mensagem.STATUS_AGUARDANDO) {
            throw new StatusInvalidoException();

        } else {
            mensagemrepo.save(mensagem);
            id = mensagem.getId();
        }

        return id;
    }

    public Mensagem recuperar (long id) throws Exception {
        return mensagemrepo.getById(id)
        .orElseThrow(() -> new MensagemNaoExisteException());
    }

    public List<Mensagem> listar() throws Exception {
        return mensagemrepo.findAll();
    }

    public Mensagem atualizar(Mensagem mensagem) throws Exception {
        return mensagemrepo.getById(mensagem.getId()).map(u -> {
            u.setUsuarioEmissor_id(mensagem.getUsuarioEmissor_id());
            u.setUsuarioReceptor_id(mensagem.getUsuarioReceptor_id());
            u.setMensagemOrigem_id(mensagem.getMensagemOrigem_id());
            u.setTexto(mensagem.getTexto());
            u.setStatus(mensagem.getStatus());
            mensagemrepo.update(u);
            return u;
        }).orElseThrow(() -> new MensagemNaoExisteException());
    }

    public void deletar(long id) throws Exception {
        Optional<Mensagem> mensagem = mensagemrepo.getById(id);
        if(mensagem.isPresent()) {
            mensagemrepo.delete(mensagem.get().getId());
        } else {
            throw new MensagemNaoExisteException();
        }
    }

}
