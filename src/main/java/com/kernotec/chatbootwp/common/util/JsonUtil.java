package com.kernotec.chatbootwp.common.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public final class JsonUtil {

    public static <T> String toString(ObjectMapper objectMapper, T object) {
        if (object != null) {
            try {
                return objectMapper.writeValueAsString(object);
            } catch (JsonProcessingException ex) {
                log.error("FAILED TO CONVERT TO STRING", ex);
            }
        }

        return null;
    }

    public static <T> T fromString(ObjectMapper objectMapper, String content, Class<T> valueType) {
        if (content != null) {
            try {
                return objectMapper.readValue(content, valueType);
            } catch (JsonProcessingException ex) {
                log.error("FAILED TO CONVERT TO {}", valueType.getSimpleName(), ex);
            }
        }

        return null;
    }
}
