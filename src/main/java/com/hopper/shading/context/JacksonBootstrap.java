package com.hopper.shading.context;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.ObjectMapper;

public class JacksonBootstrap {
  private final ObjectMapper mapper = new ObjectMapper();

  public ObjectMapper getMapper() {
    return mapper;
  }
}
