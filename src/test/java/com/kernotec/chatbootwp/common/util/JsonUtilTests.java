package com.kernotec.chatbootwp.common.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.willThrow;
import static org.mockito.Mockito.mock;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kernotec.chatbootwp.UnitTest;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class JsonUtilTests extends UnitTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    static Stream<Arguments> validObjects() {
        return Stream.of(
            Arguments.of(Map.of("key", "value"), "{\"key\":\"value\"}"),
            Arguments.of(List.of(1, 2, 3), "[1,2,3]"), Arguments.of("hello", "\"hello\""),
            Arguments.of(42, "42"), Arguments.of(3.14, "3.14"), Arguments.of(true, "true"),
            Arguments.of(null, null) // This case is handled separately
        );
    }

    static Stream<Arguments> validJsonStrings() {
        return Stream.of(
            Arguments.of("{\"key\":\"value\"}", Map.class, Map.of("key", "value")),
            Arguments.of("[1, 2, 3]", List.class, List.of(1, 2, 3)),
            Arguments.of("\"hello\"", String.class, "hello"), Arguments.of("42", Integer.class, 42),
            Arguments.of("3.14", Double.class, 3.14), Arguments.of("true", Boolean.class, true)
        );
    }

    static Stream<Arguments> invalidJsonStrings() {
        return Stream.of(
            Arguments.of("", String.class), Arguments.of("not a json", String.class),
            Arguments.of("{invalid}", Map.class), Arguments.of("[1, 2,", List.class),
            Arguments.of("null", String.class)
        );
    }

    @Nested
    class ToString {

        @Nested
        class ShouldReturnJsonString {

            @ParameterizedTest
            @MethodSource("com.kernotec.chatbootwp.common.util.JsonUtilTests#validObjects")
            void givenValidObject_thenReturnsJsonString(Object object, String expectedJson) {
                // given
                // when
                String result = JsonUtil.toString(objectMapper, object);

                // then
                assertThat(result).isEqualTo(expectedJson);
            }
        }

        @Nested
        class ShouldReturnNull {

            @Test
            void givenNullObject_thenReturnsNull() {
                // given
                Object object = null;

                // when
                String result = JsonUtil.toString(objectMapper, object);

                // then
                assertThat(result).isNull();
            }

            @Test
            void givenObjectMapperThrowsJsonProcessingException_thenReturnsNull()
                throws JsonProcessingException
            {
                // given
                ObjectMapper failingMapper = mock(ObjectMapper.class);
                willThrow(new JsonProcessingException("Test exception") {
                }).given(failingMapper)
                    .writeValueAsString(any());

                Object object = Map.of("key", "value");

                // when
                String result = JsonUtil.toString(failingMapper, object);

                // then
                assertThat(result).isNull();
            }
        }
    }

    @Nested
    class FromString {

        @Nested
        class ShouldReturnObject {

            @ParameterizedTest
            @MethodSource("com.kernotec.chatbootwp.common.util.JsonUtilTests#validJsonStrings")
            void givenValidJsonString_thenReturnsObject(String json, Class<?> type, Object expected)
            {
                // given
                // when
                Object result = JsonUtil.fromString(objectMapper, json, type);

                // then
                assertThat(result).isEqualTo(expected);
            }

            @Test
            void givenEmptyJsonObject_thenReturnsEmptyObject() {
                // given
                String json = "{}";

                // when
                Map result = JsonUtil.fromString(objectMapper, json, Map.class);

                // then
                assertThat(result).isEmpty();
            }

            @Test
            void givenJsonArray_thenReturnsList() {
                // given
                String json = "[1, 2, 3]";

                // when
                List result = JsonUtil.fromString(objectMapper, json, List.class);

                // then
                assertThat(result).containsExactly(1, 2, 3);
            }
        }

        @Nested
        class ShouldReturnNull {

            @Test
            void givenNullContent_thenReturnsNull() {
                // given
                String content = null;

                // when
                String result = JsonUtil.fromString(objectMapper, content, String.class);

                // then
                assertThat(result).isNull();
            }

            @ParameterizedTest
            @MethodSource("com.kernotec.chatbootwp.common.util.JsonUtilTests#invalidJsonStrings")
            void givenInvalidJsonString_thenReturnsNull(String invalidJson, Class<?> type) {
                // given
                // when
                Object result = JsonUtil.fromString(objectMapper, invalidJson, type);

                // then
                assertThat(result).isNull();
            }

            @Test
            void givenObjectMapperThrowsJsonProcessingException_thenReturnsNull()
                throws JsonProcessingException
            {
                // given
                ObjectMapper failingMapper = mock(ObjectMapper.class);
                willThrow(new JsonProcessingException("Test exception") {
                }).given(failingMapper)
                    .readValue(any(String.class), any(Class.class));

                // when
                String result = JsonUtil.fromString(failingMapper, "some content", String.class);

                // then
                assertThat(result).isNull();
            }
        }
    }
}
