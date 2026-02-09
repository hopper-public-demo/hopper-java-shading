package com.hopper.shading.context;

import com.auth0.jwt.internal.com.fasterxml.jackson.databind.DeserializationConfig;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.ObjectMapper;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.type.TypeFactory;

public class JacksonContextBuilder {
  private final ObjectMapper mapper;

  public JacksonContextBuilder() {
    this.mapper = new ObjectMapper();
  }

  public ObjectMapper getObjectMapper() {
    return mapper;
  }

  public DeserializationConfig getDeserializationConfig() {
    return mapper.getDeserializationConfig();
  }

  public TypeFactory getTypeFactory() {
    return mapper.getTypeFactory();
  }
}
