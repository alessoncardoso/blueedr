package br.com.blueedr.categoria;

public class CategoriaException extends Exception {
    @Override
    public String getMessage() {
        return "";
    }
}    

class CategoriaNaoExisteException extends CategoriaException {
    @Override
    public String getMessage() {
        return "A categoria não existe na base de dados.";
    }
}    

class NomeInvalidoException extends CategoriaException {
    @Override
    public String getMessage() {
        return "O nome da categoria é inválido.";
    }
}
