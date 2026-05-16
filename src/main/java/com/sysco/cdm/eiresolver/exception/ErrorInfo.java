package com.sysco.cdm.eiresolver.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * Error model to represent internal statuses
 *
 * @author ralw0871
 * @author hgun0888
 */
@AllArgsConstructor
@Getter
public enum ErrorInfo {

    // 1xxx - General Client Errors
    REQUEST_CONSTRAINT_VIOLATION(1000, "Invalid Request", "The request is invalid.", HttpStatus.BAD_REQUEST),

    // 2xxx - Request Validation Errors
    INVALID_CONTENT(2000, "Invalid Content", "The request contains invalid content.", HttpStatus.BAD_REQUEST),
    MISSING_REQUIRED_CONTENT(2001, "Missing Content", "The request is missing required content.", HttpStatus.BAD_REQUEST),

    // 3xxx - Authentication & Authorization Errors
    AUTHORIZATION_FAILED(3000, "Authorization Failed", "The user is not authorized to perform this action.", HttpStatus.UNAUTHORIZED),
    AUTHENTICATION_FAILED(3001, "Authentication Failed", "The user is not authenticated.", HttpStatus.FORBIDDEN),

    // 4xxx - Resource Not Found Errors
    NOT_FOUND(4000, "Not Found", "The requested resource was not found.", HttpStatus.NOT_FOUND),
    VENDOR_NOT_FOUND(4001, "Vendor Not Found", "The specified vendor does not exist.", HttpStatus.NOT_FOUND),
    ITEM_NOT_FOUND(4002, "Item Not Found", "The specified item does not exist.", HttpStatus.NOT_FOUND),

    // 5xxx - General Server Errors
    SERVER_ERROR(5000, "Server Error", "An unexpected server error occurred.", HttpStatus.INTERNAL_SERVER_ERROR),

    // 6xxx - Integration/Downstream Service Errors
    PROCESS_FAILURE(6000, "Process Failure", "A downstream process failed.", HttpStatus.INTERNAL_SERVER_ERROR),
    LLM_EMBEDDING_GENERATION_FAILED(6001, "LLM Embedding Generation Failed", "Failed to generate embeddings from the LLM service.", HttpStatus.INTERNAL_SERVER_ERROR),

    // 7xxx - Unsupported Operation Errors
    UNSUPPORTED_FUNCTION(7000, "Unsupported Function", "The requested function is not supported.", HttpStatus.NOT_IMPLEMENTED),

    // 8xxx - Configuration Errors (Reserved)
    CONFIGURATION_ERROR(8000, "Configuration Error", "A configuration error has occurred.", HttpStatus.INTERNAL_SERVER_ERROR),

    // 9xxx - Business Logic Errors
    BUSINESS_ERROR(9000, "Business Error", "A business rule violation occurred.", HttpStatus.BAD_REQUEST),

    // 91xx - Agreement-related Business Errors
    AGREEMENT_NOT_FOUND(9100, "Agreement Not Found", "The specified agreement does not exist.", HttpStatus.NOT_FOUND),
    AGREEMENT_ALREADY_EXISTS(9101, "Agreement Already Exists", "An agreement with the same identifier already exists.", HttpStatus.CONFLICT),

    // 92xx - Anomaly Detection Errors
    INSUFFICIENT_DATA_FOR_ANALYSIS(9200, "Insufficient Data", "Not enough data points for anomaly analysis.", HttpStatus.BAD_REQUEST),

    // 93xx - Training Lifecycle Errors
    TRAINING_CANCELLED(9300, "Training Cancelled", "The training job was cancelled by the user.", HttpStatus.OK),
    TRAINING_NOT_CANCELLABLE(9301, "Not Cancellable", "The training job is not in a cancellable state.", HttpStatus.CONFLICT),

    // 10xxx - Data Access and Persistence Errors
    // 101xx - Agreement-related Data Errors
    INVALID_AGREEMENT_DATA(10100, "Invalid Agreement Data", "The provided agreement data is invalid.", HttpStatus.BAD_REQUEST),
    AGREEMENT_UPDATE_FAILED(10101, "Agreement Update Failed", "Failed to update the agreement.", HttpStatus.INTERNAL_SERVER_ERROR);


    private final int id;
    private final String title;
    private final String message;
    private final HttpStatus httpStatus;
}
