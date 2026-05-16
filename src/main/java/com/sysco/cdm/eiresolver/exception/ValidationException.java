package com.sysco.cdm.eiresolver.exception;

/**
 * Validation exception
 *
 * @author : ralw0871
 * date : 2/12/26
 */
public class ValidationException extends GenericRuntimeException {

    public ValidationException(ErrorInfo errorInfo) {
        super(errorInfo);
    }

    public ValidationException(ErrorInfo errorInfo, String message) {
        super(errorInfo, message);
    }
}
