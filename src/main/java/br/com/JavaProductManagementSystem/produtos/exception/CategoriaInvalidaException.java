package br.com.JavaProductManagementSystem.produtos.exception;

public class CategoriaInvalidaException extends RuntimeException {

    public CategoriaInvalidaException(String mensagem) {
        super(mensagem);
    }

    public CategoriaInvalidaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}