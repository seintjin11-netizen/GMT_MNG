package com.gcp.iot.web.cc;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;

public class ObjectToJsonStringDeserializer extends JsonDeserializer<String> {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String deserialize(JsonParser p, DeserializationContext ctxt) throws IOException, JacksonException {
        Object value = p.readValueAs(Object.class);
        return objectMapper.writeValueAsString(value); // JSON 객체 그대로 String으로 변환
    }
}
