package com.hopper.shading;

import com.auth0.jwt.internal.com.fasterxml.jackson.databind.JsonDeserializer;
import com.auth0.jwt.internal.com.fasterxml.jackson.databind.ObjectMapper;
import com.hopper.shading.deserialization.ShadedDeserializerUsage;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
  public static void main(String[] args) {
    ObjectMapper mapper = new ObjectMapper();
    ShadedDeserializerUsage usage = new ShadedDeserializerUsage(mapper);

    System.out.println("Creating bean deserializer...");
    JsonDeserializer<?> deser = usage.createBeanDeserializer();
    System.out.println("Created deserializer: " + deser.getClass().getName());

  }


}