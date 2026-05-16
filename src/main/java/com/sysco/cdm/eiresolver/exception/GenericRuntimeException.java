package com.sysco.cdm.eiresolver.exception;

import lombok.Getter;

/**
 * @author : ralw0871
 * date : 12/4/25
 */
@Getter
public class GenericRuntimeException extends RuntimeException{

    private final ErrorInfo errorInfo;

    public GenericRuntimeException(ErrorInfo errorInfo) {
        super(errorInfo.getMessage());
        this.errorInfo = errorInfo;
    }

    public GenericRuntimeException(ErrorInfo errorInfo, String message) {
        super(message);
        this.errorInfo = errorInfo;
    }
}
