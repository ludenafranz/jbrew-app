package unl.edu.cc.jbrew.exception;

public class CredentialInalidException extends RuntimeException {

    public CredentialInalidException() {
        super("Credential inalida");
    }

    public CredentialInalidException(String message) {
        super(message);
    }

    public CredentialInalidException(String message, Throwable cause) {
        super(message, cause);
    }
}
