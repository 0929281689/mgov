package com.tist.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

/**
 * 轉換json
 * 
 * @author Franky
 */
public class JsonUtils {

    private static final ObjectMapper DEFAULT_MAPPER;

    private static final ObjectMapper UNDERSCORE_MAPPER;
    static {
        DEFAULT_MAPPER = new ObjectMapper();

        UNDERSCORE_MAPPER = new ObjectMapper();
        UNDERSCORE_MAPPER.setPropertyNamingStrategy(PropertyNamingStrategy.SNAKE_CASE);
        UNDERSCORE_MAPPER.registerModule(new JavaTimeModule());
        UNDERSCORE_MAPPER
            .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
    }

    private JsonUtils() {

    }

    /**
     * 將物件轉換為JSON字串
     * 
     * @param object
     * @return
     * @throws JsonProcessingException
     */
    public static String stringify(Object object) throws JsonProcessingException {
        return DEFAULT_MAPPER.writeValueAsString(object);
    }

    /**
     * 將物件轉換為JSON字串但是key的命名會改為underscore
     * 
     * @param object
     * @return
     * @throws JsonProcessingException
     */
    public static String stringifyWithUnderscore(Object object)
        throws JsonProcessingException {
        return UNDERSCORE_MAPPER.writeValueAsString(object);
    }

    /**
     * 將物件轉換成JSON字串後再BASE64
     * 
     * @param object
     * @return
     * @throws JsonProcessingException
     */
    public static String stringifyThenBase64(Object object)
        throws JsonProcessingException {
        String json = stringify(object);
        return Base64.getEncoder().encodeToString(json.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 將物件轉換成JSON字串後再BASE64 但是key的命名會改為underscore
     * 
     * @param object
     * @return
     * @throws JsonProcessingException
     */
    public static String stringifyWithUnderscoreThenBase64(Object object)
        throws JsonProcessingException {
        String json = stringifyWithUnderscore(object);
        return Base64.getEncoder().encodeToString(json.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 將JSON字串轉換成Map
     * 
     * @param json
     * @return
     * @throws IOException
     */
    public static Map<String, String> parseToMap(String json) throws IOException {
        TypeReference<HashMap<String, String>> typeRef = new TypeReference<HashMap<String, String>>() {
        };
        return DEFAULT_MAPPER.readValue(json, typeRef);
    }

    /**
     * 將JSON字串轉成List
     * 
     * @param json
     * @param clazz
     * @return
     * @throws IOException
     */
    public static <T> List<T> parseToList(String json, Class<T> clazz)
        throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(
            json,
            mapper.getTypeFactory().constructCollectionType(List.class, clazz));

    }

    /**
     * 將BASE64字串還原成JSON字串再轉換成Map
     * 
     * @param input
     * @return
     * @throws JsonParseException
     * @throws JsonMappingException
     * @throws IOException
     */
    public static Map<String, String> base64DecodeThenParseToMap(String input)
        throws IOException {
        String json = new String(Base64.getDecoder().decode(input), "UTF-8");
        return parseToMap(json);
    }

    /**
     * 將BASE64字串還原成JSON字串再轉換成List
     * 
     * @param input
     * @param clazz
     * @return
     * @throws IOException
     */
    public static <T> List<T> base64DecodeThenParseToList(String input, Class<T> clazz)
        throws IOException {
        String json = new String(Base64.getDecoder().decode(input), "UTF-8");
        return parseToList(json, clazz);
    }
}
