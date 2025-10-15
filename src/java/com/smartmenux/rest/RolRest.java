package com.smartmenux.rest;

import com.smartmenux.controller.RolController;
import com.smartmenux.model.Rol;
import java.util.List;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 * Endpoints REST para gestionar roles
 * Base URL: http://localhost:8080/smartmenux/api/roles
 */
@Path("/roles")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RolRest {
    
    private RolController controller = new RolController();
    
    /**
     * GET /api/roles
     * Obtener todos los roles
     */
    @GET
    public Response obtenerTodos() {
        try {
            List<Rol> roles = controller.obtenerTodos();
            return Response.ok(roles).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * GET /api/roles/{id}
     * Obtener un rol por ID
     */
    @GET
    @Path("/{id}")
    public Response obtenerPorId(@PathParam("id") int id) {
        try {
            Rol rol = controller.obtenerPorId(id);
            
            if (rol != null) {
                return Response.ok(rol).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Rol no encontrado\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * POST /api/roles
     * Crear un nuevo rol
     */
    @POST
    public Response crear(Rol rol) {
        try {
            if (rol.getNombre() == null || rol.getNombre().trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El nombre del rol es obligatorio\"}")
                        .build();
            }
            
            boolean creado = controller.crear(rol);
            
            if (creado) {
                return Response.status(Response.Status.CREATED)
                        .entity(rol)
                        .build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo crear el rol\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * PUT /api/roles/{id}
     * Actualizar un rol
     */
    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") int id, Rol rol) {
        try {
            Rol existente = controller.obtenerPorId(id);
            if (existente == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Rol no encontrado\"}")
                        .build();
            }
            
            if (rol.getNombre() == null || rol.getNombre().trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El nombre del rol es obligatorio\"}")
                        .build();
            }
            
            rol.setId(id);
            boolean actualizado = controller.actualizar(rol);
            
            if (actualizado) {
                return Response.ok(rol).build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo actualizar el rol\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * DELETE /api/roles/{id}
     * Eliminar un rol
     */
    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") int id) {
        try {
            Rol rol = controller.obtenerPorId(id);
            if (rol == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Rol no encontrado\"}")
                        .build();
            }
            
            boolean eliminado = controller.eliminar(id);
            
            if (eliminado) {
                return Response.ok()
                        .entity("{\"mensaje\": \"Rol eliminado correctamente\"}")
                        .build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo eliminar el rol\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
}