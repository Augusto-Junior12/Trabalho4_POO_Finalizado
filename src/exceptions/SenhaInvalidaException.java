package exceptions;

 // Exceção lançada quando a senha informada não corresponde à senha cadastrada.
public class SenhaInvalidaException extends Exception {

    // Construtor que recebe uma mensagem personalizada
    public SenhaInvalidaException(String mensagem) {
        super(mensagem);
    }
}

