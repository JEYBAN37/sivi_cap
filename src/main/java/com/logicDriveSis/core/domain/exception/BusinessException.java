package com.logicDriveSis.core.domain.exception;

import com.logicDriveSis.core.domain.exception.codigos.CodigosErrorNegocio;
import com.logicDriveSis.core.domain.exception.codigos.TipoError;
import java.io.Serial;
import java.util.function.Supplier;

public class BusinessException extends ApplicationException {

    @Serial
    private static final long serialVersionUID = 1L;

    public enum Type {
        ERROR_BASE(new Error(CodigosErrorNegocio.NEGOCIO_1, TipoError.NEGOCIO, "Error Mensaje Corto", "descripcion especifica del error")),
        CONFLICTO_HORARIO(new Error(CodigosErrorNegocio.NEGOCIO_2, TipoError.NEGOCIO, "Conflicto de Horario", "La persona ya tiene una actividad asignada en el mismo horario"));

        private final Error error;

        Type(Error error) {
            this.error = error;
        }

        public Error getError() {
            return error;
        }

        public BusinessException build() {
            return new BusinessException(this);
        }

        public BusinessException build(String customMessage) {
            return new BusinessException(this, customMessage);
        }

        public BusinessException build(String customMessage, Throwable cause) {
            return new BusinessException(this, customMessage, cause);
        }

        public BusinessException build(Throwable cause) {
            return new BusinessException(this, cause);
        }

        public Supplier<Throwable> defer() {
            return () -> new BusinessException(this);
        }

        public Supplier<Throwable> defer(String customMessage) {
            return () -> new BusinessException(this, customMessage);
        }
    }

    // 1. Constructor por defecto con Enum Type
    public BusinessException(Type type) {
        super(type.error);
    }

    // 2. Constructor con Enum Type + Causa
    public BusinessException(Type type, Throwable cause) {
        super(type.error, cause);
    }

    // 3. NUEVO: Constructor con Enum Type + Mensaje Parametrizado/Personalizado
    public BusinessException(Type type, String customMessage) {
        super(crearErrorConMensajePersonalizado(type.error, customMessage));
    }

    // 4. NUEVO: Constructor con Enum Type + Mensaje Parametrizado + Causa
    public BusinessException(Type type, String customMessage, Throwable cause) {
        super(crearErrorConMensajePersonalizado(type.error, customMessage), cause);
    }

    // 5. NUEVO: Constructor directo con mensaje libre (si no quieres depender del Enum)
    public BusinessException(String customMessage) {
        super(new Error(CodigosErrorNegocio.NEGOCIO_1, TipoError.NEGOCIO, "Error de Negocio", customMessage));
    }

    /**
     * Método auxiliar para clonar/crear el objeto Error actualizando el mensaje descriptivo
     */
    private static Error crearErrorConMensajePersonalizado(Error baseError, String customMessage) {
        if (baseError == null) {
            return new Error(CodigosErrorNegocio.NEGOCIO_1, TipoError.NEGOCIO, "Error de Negocio", customMessage);
        }

        return new Error(
                baseError.id(),
                baseError.tipo(),
                baseError.mensaje(),
                customMessage
        );
    }
}