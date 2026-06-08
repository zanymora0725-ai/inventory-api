package com.inventory.auth;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/auth")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.TEXT_PLAIN)
public class AuthResource {

    @Inject
    JwtService jwtService;

    @POST
    @Path("/login")
    public String login(LoginRequest request) {

        if ("admin".equals(request.name)
                && "admin123".equals(request.password)) {

            return jwtService.generateToken(request.name);
        }

        throw new NotAuthorizedException("Usuario o contraseña incorrectos");
    }
}
