package unl.edu.cc.jbrew.exception;

public class AlreadyEntityException extends RuntimeException {

    public AlreadyEntityException() {
        this("Entidad ya existente");
    }

    public AlreadyEntityException(String message) {
        super(message);
    }

    public AlreadyEntityException(String message, Throwable cause) {
        super(message, cause);
    }
}
