package br.com.blueedr.usuario;

public class UsuarioException extends Exception {
    @Override
    public String getMessage() {
        return "";
    }
}    

class UsuarioNaoExisteException extends UsuarioException {
    @Override
    public String getMessage() {
        return "O usuário não existe na base de dados.";
    }
}    

class EmailInvalidoException extends UsuarioException {
    @Override
    public String getMessage() {
        return "O e-mail do usuário é inválido.";
    }
}

class NomeInvalidoException extends UsuarioException {
    @Override
    public String getMessage() {
        return "O nome do usuário é inválido.";
    }
}

class SenhaInvalidaException extends UsuarioException {
    @Override
    public String getMessage() {
        return "A senha do usuário é inválida.";
    }
}


