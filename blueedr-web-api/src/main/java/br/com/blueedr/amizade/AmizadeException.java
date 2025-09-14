package br.com.blueedr.amizade;

public class AmizadeException extends Exception {
    @Override
    public String getMessage() {
        return "";
    }
}    

class AmizadeNaoExisteException extends AmizadeException {
    @Override
    public String getMessage() {
        return "A amizade não existe na base de dados.";
    }
}    

class IdUsuarioOrigemInvalidoException extends AmizadeException {
    @Override
    public String getMessage() {
        return "O id do usuário origem é inválido.";
    }
}

class IdUsuarioDestinoInvalidoException extends AmizadeException {
    @Override
    public String getMessage() {
        return "O id do usuário destino é inválido.";
    }
}

class MesmoIdInvalidoException extends AmizadeException {
    @Override
    public String getMessage() {
        return "Mesmo ID inválido.";
    }
}

class StatusModeracaoInvalidoException extends AmizadeException {
    @Override
    public String getMessage() {
        return "O status moderacao é inválido.";
    }
}
