package com.hopper.shading.context;

import com.auth0.jwt.internal.com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.auth0.jwt.internal.com.fasterxml.jackson.core.JsonParser;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.*;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.introspect.Annotated;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.introspect.ObjectIdInfo;

public class Context extends DeserializationContext {

  public Context(DeserializationContext src,
                 DeserializationConfig config,
                 JsonParser jp,
                 InjectableValues values) {
    super(src, config, jp, values);
  }

  @Override
  public ReadableObjectId findObjectId(Object o, ObjectIdGenerator<?> objectIdGenerator) {
    return null;
  }

  @Override
  public JsonDeserializer<Object> deserializerInstance(Annotated annotated, Object o) throws JsonMappingException {
    return null;
  }

  @Override
  public KeyDeserializer keyDeserializerInstance(Annotated annotated, Object o) throws JsonMappingException {
    return null;
  }

  @Override
  public ObjectIdGenerator<?> objectIdGeneratorInstance(Annotated annotated, ObjectIdInfo objectIdInfo) throws JsonMappingException {
    return null;
  }
}
