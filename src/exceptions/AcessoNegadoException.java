package exceptions;

 // Exceção lançada quando um usuário tenta acessar uma área
public class AcessoNegadoException extends Exception {

    // Construtor que recebe uma mensagem personalizada
    public AcessoNegadoException(String mensagem) {
        super(mensagem);
    }
}

