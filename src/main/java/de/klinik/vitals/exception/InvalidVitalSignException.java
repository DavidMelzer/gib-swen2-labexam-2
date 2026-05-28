package de.klinik.vitals.exception;

public class InvalidVitalSignException extends RuntimeException {
    public InvalidVitalSignException(String message) {
        super(message);
    }
}
