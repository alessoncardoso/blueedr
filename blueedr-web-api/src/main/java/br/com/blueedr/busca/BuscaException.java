package br.com.blueedr.busca;

public class BuscaException extends Exception {
    @Override
    public String getMessage() {
        return "";
    }
}    

class BuscaNaoExisteException extends BuscaException {
    @Override
    public String getMessage() {
        return "Busca não existe na base de dados.";
    }
}    

class IdUsuarioInvalidoException extends BuscaException {
    @Override
    public String getMessage() {
        return "O id do usáurio é inválido.";
    }
}

class PalavraChaveInvalidoException extends BuscaException {
    @Override
    public String getMessage() {
        return "A palavra chave é inválida.";
    }
}
