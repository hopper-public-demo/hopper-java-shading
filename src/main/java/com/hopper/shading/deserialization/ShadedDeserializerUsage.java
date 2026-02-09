package com.hopper.shading.deserialization;

import com.auth0.jwt.internal.com.fasterxml.jackson.core.JsonFactory;
import com.auth0.jwt.internal.com.fasterxml.jackson.core.JsonParser;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.*;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.introspect.BasicBeanDescription;
import com.hopper.shading.context.Context;

import java.util.HashMap;

public class ShadedDeserializerUsage {
  private final ObjectMapper mapper;

  public ShadedDeserializerUsage(ObjectMapper mapper) {
    this.mapper = mapper;
  }

  public JsonDeserializer<?> createBeanDeserializer() {
    try {
      // 1) Trigger the static initializer
      BeanDeserializerFactory factory = BeanDeserializerFactory.instance;
      // {"clazz": "BeanDeserializerFactory", "signature": "<clinit>"}

      // 2) Build a minimal DeserializationContext
      DeserializationConfig config = mapper.getDeserializationConfig();
      JsonParser parser = new JsonFactory().createJsonParser("{}"); // dummy JSON
      DeserializationContext ctxt = new Context(null, config, parser, null);

      // 3) Describe the target type (Map<String,Object>)
      JavaType type = mapper.getTypeFactory()
          .constructMapType(HashMap.class, String.class, Object.class);

      // 4) Build an AnnotatedClass for that type
      AnnotatedClass ac = AnnotatedClass.construct(
          type.getRawClass(),
          config.getAnnotationIntrospector(),
          /* mixIns */ null
      );

      // 5) Use the public forOtherUse(...) to get a BeanDescription
      BasicBeanDescription desc =
          BasicBeanDescription.forOtherUse(config, type, ac);

      // 6) Call into BasicDeserializerFactory via createBeanDeserializer(...)
      return factory.createBeanDeserializer(ctxt, type, desc);
    } catch (Exception e) {
      throw new RuntimeException("Failed to build shaded deserializer", e);
    }
  }
}