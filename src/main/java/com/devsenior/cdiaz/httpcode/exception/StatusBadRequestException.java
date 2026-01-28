package com.devsenior.cdiaz.httpcode.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value=HttpStatus.CONFLICT, reason = "El valor procesado no es correcto")
public class StatusBadRequestException extends RuntimeException {
}
