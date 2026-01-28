package com.devsenior.cdiaz.httpcode.exception;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException() {
        super("El usuario no ha sido encontrado en el sistema");
    }

    public UserNotFoundException(String message) {
        super(message);
    }
}
