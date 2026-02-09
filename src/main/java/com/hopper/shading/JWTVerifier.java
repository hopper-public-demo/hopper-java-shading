package com.hopper.shading;

import com.auth0.jwt.JWTSigner;

import java.util.HashMap;
import java.util.Map;

public class JWTVerifier {
  public static void main(String[] args) throws Exception {
    String secret = "my-shared-secret";

    // 1) Sign
    JWTSigner signer = new JWTSigner(secret);
    Map<String,Object> claims = new HashMap<>();
    claims.put("sub", "123456");
    claims.put("name", "Noy Duany");
    String token = signer.sign(claims);

    // 2) Verify
    com.auth0.jwt.JWTVerifier verifier = new com.auth0.jwt.JWTVerifier(secret);
    Map<String,Object> decoded = verifier.verify(token);

    System.out.println("Decoded claims: " + decoded);
  }
}
