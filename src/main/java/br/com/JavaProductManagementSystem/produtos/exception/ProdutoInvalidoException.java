package br.com.JavaProductManagementSystem.produtos.exception;

public class ProdutoInvalidoException extends RuntimeException {

    public ProdutoInvalidoException(String mensagem) {
        super(mensagem);
    }

    public ProdutoInvalidoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}