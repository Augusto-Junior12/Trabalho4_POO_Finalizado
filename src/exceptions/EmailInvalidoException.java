package exceptions;
 // Herda de Exception para permitir tratamento obrigatório (checked exception)
public class EmailInvalidoException extends Exception {

    // Construtor que recebe uma mensagem personalizada
    public EmailInvalidoException(String mensagem) {
        super(mensagem);
    }
}
