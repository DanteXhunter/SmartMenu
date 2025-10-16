package com.smartmenux.rest;

import com.smartmenux.controller.ProveedorController;
import com.smartmenux.model.Proveedor;
import java.util.List;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 * Endpoints REST para gestionar proveedores
 * Base URL: http://localhost:8080/smartmenux/api/proveedores
 */
@Path("/proveedores")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProveedorRest {
    
    private ProveedorController controller = new ProveedorController();
    
    /**
     * GET /api/proveedores
     * Obtener todos los proveedores
     */
    @GET
    public Response obtenerTodos() {
        try {
            List<Proveedor> proveedores = controller.obtenerTodos();
            return Response.ok(proveedores).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * GET /api/proveedores/{id}
     * Obtener un proveedor por ID
     */
    @GET
    @Path("/{id}")
    public Response obtenerPorId(@PathParam("id") int id) {
        try {
            Proveedor proveedor = controller.obtenerPorId(id);
            
            if (proveedor != null) {
                return Response.ok(proveedor).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Proveedor no encontrado\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * POST /api/proveedores
     * Crear un nuevo proveedor
     */
    @POST
    public Response crear(Proveedor proveedor) {
        try {
            if (proveedor.getNombre() == null || proveedor.getNombre().trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El nombre es obligatorio\"}")
                        .build();
            }
            
            boolean creado = controller.crear(proveedor);
            
            if (creado) {
                return Response.status(Response.Status.CREATED)
                        .entity(proveedor)
                        .build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo crear el proveedor\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * PUT /api/proveedores/{id}
     * Actualizar un proveedor
     */
    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") int id, Proveedor proveedor) {
        try {
            Proveedor existente = controller.obtenerPorId(id);
            if (existente == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Proveedor no encontrado\"}")
                        .build();
            }
            
            if (proveedor.getNombre() == null || proveedor.getNombre().trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El nombre es obligatorio\"}")
                        .build();
            }
            
            proveedor.setId(id);
            boolean actualizado = controller.actualizar(proveedor);
            
            if (actualizado) {
                return Response.ok(proveedor).build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo actualizar el proveedor\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * DELETE /api/proveedores/{id}
     * Eliminar un proveedor
     */
    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") int id) {
        try {
            Proveedor proveedor = controller.obtenerPorId(id);
            if (proveedor == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Proveedor no encontrado\"}")
                        .build();
            }
            
            boolean eliminado = controller.eliminar(id);
            
            if (eliminado) {
                return Response.ok()
                        .entity("{\"mensaje\": \"Proveedor eliminado correctamente\"}")
                        .build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo eliminar el proveedor\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
}