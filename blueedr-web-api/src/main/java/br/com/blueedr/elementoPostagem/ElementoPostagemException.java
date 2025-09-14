package br.com.blueedr.elementoPostagem;

public class ElementoPostagemException extends Exception {
    @Override
    public String getMessage() {
        return "";
    }
}    

class ElementoPostagemNaoExisteException extends ElementoPostagemException {
    @Override
    public String getMessage() {
        return "O usuário não existe na base de dados.";
    }
}    

class IdCategoriaInvalidoException extends ElementoPostagemException {
    @Override
    public String getMessage() {
        return "O id da categoria é inválido.";
    }
}

class IdPostagemInvalidoException extends ElementoPostagemException {
    @Override
    public String getMessage() {
        return "O id da postagem é inválido.";
    }
}

class InformacaoInvalidaException extends ElementoPostagemException {
    @Override
    public String getMessage() {
        return "A informação é inválida.";
    }
}
