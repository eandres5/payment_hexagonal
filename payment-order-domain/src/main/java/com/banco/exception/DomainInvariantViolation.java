package com.banco.exception;

public class DomainInvariantViolation extends RuntimeException {
    /**
     * Este meotodo captura exceptiones.
     *
     * @param message mensaje de error
     */
    public DomainInvariantViolation(final String message) {
        super(message);
    }
}
