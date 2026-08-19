package com.logicDriveSis.core.domain.exception;




import com.logicDriveSis.core.domain.exception.codigos.TipoError;

import java.io.Serial;
import java.io.Serializable;

public class ApplicationException extends RuntimeException implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    private final Error error;


    public ApplicationException(Error error) {
        this.error = error;
    }

    public ApplicationException(Error error, Throwable cause) {
        super(cause);
        this.error = error;
    }

    public String getId() {
        return error.id();
    }

    public TipoError getErrorType() {
        return error.tipo();
    }

    @Override
    public String getMessage() {
        return error.mensaje();
    }

    public String getDetail() {
        return error.detalle();
    }
}
