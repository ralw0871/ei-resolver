package com.sysco.cdm.eiresolver.exception;

/**
 * Thrown by pipeline tasks when a cancellation request is detected.
 * Caught by {@code @Task} methods to short-circuit processing and
 * transition the pipeline to its {@code GenerateResponse} task.
 *
 * @author : ralw0871
 * date : 3/26/26
 */
public class TrainingCancelledException extends GenericRuntimeException {

    public TrainingCancelledException() {
        super(ErrorInfo.TRAINING_CANCELLED);
    }

    public TrainingCancelledException(String message) {
        super(ErrorInfo.TRAINING_CANCELLED, message);
    }
}

