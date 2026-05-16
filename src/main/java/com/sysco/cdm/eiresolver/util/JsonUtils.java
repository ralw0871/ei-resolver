package com.sysco.cdm.eiresolver.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sysco.cdm.eiresolver.exception.ErrorInfo;
import com.sysco.cdm.eiresolver.exception.GenericRuntimeException;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Handle JSON conversion related utility operations.
 */
public final class JsonUtils {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonUtils() {
    }

    /**
     * Convert object to JSON string
     *
     * @param object : [Object] Object to be converted
     * @return : [String] JSON string
     */
    public static String convertToJson(Object object) {
        try {
            return MAPPER.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            throw new GenericRuntimeException(ErrorInfo.INVALID_CONTENT, e.getMessage());
        }
    }

    /**
     * Convert JSON string to Object
     *
     * @param json : [String] JSON string
     * @param classType : [Class<T>] Class type to convert
     * @return : [T] Converted object
     * @param <T> : Generic type
     */
    public static <T> T convertToObject(String json, Class<T> classType) {
        try {
            return MAPPER.readValue(json, classType);
        } catch (IOException e) {
            throw new GenericRuntimeException(ErrorInfo.INVALID_CONTENT, e.getMessage());
        }
    }

    /**
     * Convert JSON string to Object using TypeReference (supports generics e.g. List, Map)
     *
     * @param json          : [String] JSON string
     * @param typeReference : [TypeReference<T>] Type reference to convert
     * @return : [T] Converted object
     * @param <T> : Generic type
     */
    public static <T> T convertToObject(String json, TypeReference<T> typeReference) {
        try {
            return MAPPER.readValue(json, typeReference);
        } catch (IOException e) {
            throw new GenericRuntimeException(ErrorInfo.INVALID_CONTENT, e.getMessage());
        }
    }

    /**
     * Convert JSON byte array to Object
     *
     * @param json : [byte[]] JSON byte array
     * @param classType : [Class<T>] Class type to convert
     * @return : [T] Converted object
     * @param <T> : Generic type
     */
    public static <T> T convertToObject(byte[] json, Class<T> classType) {
        try {
            return MAPPER.readValue(json, classType);
        } catch (IOException e) {
            throw new GenericRuntimeException(ErrorInfo.INVALID_CONTENT, e.getMessage());
        }
    }

    /**
     * Sanitize LLM JSON output by removing markdown code blocks and converting to HashMap
     *
     * @param llmOutput : [String] Raw LLM output that may contain markdown code blocks
     * @return : [Map<String, Object>] HashMap containing parsed JSON data
     */
    public static Map<String, Object> sanitizeLlmJsonOutput(String llmOutput) {
        if (llmOutput == null || llmOutput.trim().isEmpty()) {
            throw new GenericRuntimeException(ErrorInfo.INVALID_CONTENT, "LLM output is null or empty");
        }

        String sanitized = llmOutput.trim();

        if (sanitized.startsWith("```")) {
            sanitized = sanitized.replaceFirst("^```(json)?\\s*", "");
            sanitized = sanitized.replaceFirst("```\\s*$", "");
            sanitized = sanitized.trim();
        }

        try {
            return MAPPER.readValue(sanitized, new TypeReference<HashMap<String, Object>>() {});
        } catch (JsonProcessingException e) {
            throw new GenericRuntimeException(ErrorInfo.INVALID_CONTENT,
                "Failed to parse LLM output as JSON: " + e.getMessage());
        }
    }
}
