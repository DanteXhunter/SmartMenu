package com.smartmenux.rest;

import com.smartmenux.controller.ClienteController;
import com.smartmenux.model.Cliente;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

/**
 * Servicio REST para manejar los clientes
 */
@Path("/clientes")
public class ClienteRest {

    private final ClienteController controller = new ClienteController();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Cliente> obtenerTodos() {
        return controller.obtenerTodos();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Cliente obtenerPorId(@PathParam("id") int id) {
        return controller.obtenerPorId(id);
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String crear(Cliente cliente) {
        boolean exito = controller.crear(cliente);
        return exito ? "{\"mensaje\": \"Cliente creado correctamente\"}" :
                       "{\"error\": \"No se pudo crear el cliente\"}";
    }

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String actualizar(@PathParam("id") int id, Cliente cliente) {
        cliente.setId(id);
        boolean exito = controller.actualizar(cliente);
        return exito ? "{\"mensaje\": \"Cliente actualizado correctamente\"}" :
                       "{\"error\": \"No se pudo actualizar el cliente\"}";
    }

    @DELETE
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public String eliminar(@PathParam("id") int id) {
        boolean exito = controller.eliminar(id);
        return exito ? "{\"mensaje\": \"Cliente eliminado correctamente\"}" :
                       "{\"error\": \"No se pudo eliminar el cliente\"}";
    }
}
