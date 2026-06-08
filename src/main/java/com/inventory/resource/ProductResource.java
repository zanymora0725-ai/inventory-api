package com.inventory.resource;

import com.inventory.dto.ProductRequestDTO;
import com.inventory.dto.ProductResponseDTO;
import com.inventory.service.ProductService;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/products")
@Authenticated
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

    @Inject
    ProductService service;

    @GET
    public List<ProductResponseDTO> getAll() {
        return service.getAll();
    }

    @GET
    @Path("/{id}")
    public ProductResponseDTO getById(@PathParam("id") Long id) {
        return service.getById(id);
    }

    @POST
    public ProductResponseDTO create(@Valid ProductRequestDTO dto) {
        return service.create(dto);
    }

    @PUT
    @Path("/{id}")
    public ProductResponseDTO update(
            @PathParam("id") Long id,
            @Valid ProductRequestDTO dto) {

        return service.update(id, dto);
    }

    @DELETE
    @Path("/{id}")
    public String delete(@PathParam("id") Long id) {

        boolean deleted = service.delete(id);

        if (deleted) {
            return "Producto eliminado";
        }

        return "Producto no encontrado";
    }
}