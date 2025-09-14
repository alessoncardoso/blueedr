package br.com.blueedr.postagem;

public class PostagemException extends Exception {
    @Override
    public String getMessage() {
        return "";
    }
}    

class PostagemNaoExisteException extends PostagemException {
    @Override
    public String getMessage() {
        return "O usuário não existe na base de dados.";
    }
}    

class IdUsuarioInvalidoException extends PostagemException {
    @Override
    public String getMessage() {
        return "O IdUsuario é inválido.";
    }
}

class DescricaoInvalidoException extends PostagemException {
    @Override
    public String getMessage() {
        return "A descrição é inválida.";
    }
}

class StatusInvalidoException extends PostagemException {
    @Override
    public String getMessage() {
        return "O status é inválido.";
    }
}
