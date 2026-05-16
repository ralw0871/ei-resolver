package com.sysco.cdm.eiresolver.exception;

/**
 * Thrown when the Python ML service cannot be reached or returns a non-2xx response.
 *
 * @author : ralw0871
 * date : 4/1/26
 */
public class MlServiceUnavailableException extends RuntimeException {

    public MlServiceUnavailableException(String message) {
        super(message);
    }

    public MlServiceUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}

