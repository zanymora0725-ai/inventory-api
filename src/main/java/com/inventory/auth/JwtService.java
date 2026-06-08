package com.inventory.auth;

import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Set;

@ApplicationScoped
public class JwtService {

    public String generateToken(String username) {

        return Jwt.issuer("inventory-api")
                .upn(username)
                .groups(Set.of("USER"))
                .expiresIn(3600)
                .sign();
    }
}
