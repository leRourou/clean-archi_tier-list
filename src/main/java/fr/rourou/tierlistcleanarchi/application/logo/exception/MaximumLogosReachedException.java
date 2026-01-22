package fr.rourou.tierlistcleanarchi.application.logo.exception;

public class MaximumLogosReachedException extends RuntimeException {
    public MaximumLogosReachedException(String message) {
        super(message);
    }
}
