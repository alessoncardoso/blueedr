package br.com.blueedr.reacaoPostagem;

public class ReacaoPostagemException extends Exception {
    @Override
    public String getMessage() {
        return "";
    }
}    

class ReacaoPostagemNaoExisteException extends ReacaoPostagemException {
    @Override
    public String getMessage() {
        return "A reação de postagem não existe na base de dados.";
    }
}

class IdUsuarioInvalidoException extends ReacaoPostagemException {
    @Override
    public String getMessage() {
        return "O id do usuario é inválido.";
    }
}

class IdPostagemInvalidoException extends ReacaoPostagemException {
    @Override
    public String getMessage() {
        return "O id da postagem é inválido.";
    }
}

class TipoReacaoInvalidoException extends ReacaoPostagemException {
    @Override
    public String getMessage() {
        return "O tipo de reaçao é inválido.";
    }
}
