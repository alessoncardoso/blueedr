package br.com.blueedr.mensagem;

public class MensagemException extends Exception {
    @Override
    public String getMessage() {
        return "";
    }
}    

class MensagemNaoExisteException extends MensagemException {
    @Override
    public String getMessage() {
        return "A mensagem não existe na base de dados.";
    }
}    

class IdUsuarioEmissorInvalidoException extends MensagemException {
    @Override
    public String getMessage() {
        return "O id do usuário emissor inválido.";
    }
}

class IdUsuarioReceptorInvalidoException extends MensagemException {
    @Override
    public String getMessage() {
        return "O id do usuário receptor inválido.";
    }
}

class MesmoIdInvalidoException extends MensagemException {
    @Override
    public String getMessage() {
        return "Mesmo IDs inválidos.";
    }
}

class StatusInvalidoException extends MensagemException {
    @Override
    public String getMessage() {
        return "Status inválido.";
    }
}

