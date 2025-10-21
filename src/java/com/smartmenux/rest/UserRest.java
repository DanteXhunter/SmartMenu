package com.smartmenux.rest;

import com.smartmenux.controller.UserController;
import com.smartmenux.model.User;
import java.util.List;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 * Endpoints REST para gestionar usuarios
 * Base URL: http://localhost:8080/smartmenux/api/users
 */
@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserRest {
    
    private UserController controller = new UserController(); // ✅ CORREGIDO
    
    /**
     * GET /api/users
     * Obtener todos los usuarios
     */
    @GET
    public Response obtenerTodos() {
        try {
            List<User> users = controller.obtenerTodos();
            return Response.ok(users).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * GET /api/users/{id}
     * Obtener un usuario por ID
     */
    @GET
    @Path("/{id}")
    public Response obtenerPorId(@PathParam("id") int id) {
        try {
            User user = controller.obtenerPorId(id);
            
            if (user != null) {
                return Response.ok(user).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Usuario no encontrado\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * GET /api/users/rol/{idRol}
     * Obtener usuarios por rol
     */
    @GET
    @Path("/rol/{idRol}")
    public Response obtenerPorRol(@PathParam("idRol") int idRol) {
        try {
            List<User> users = controller.obtenerPorRol(idRol);
            return Response.ok(users).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * POST /api/users
     * Crear un nuevo usuario
     */
    @POST
    public Response crear(User user) {
        try {
            // Validaciones
            if (user.getNombre() == null || user.getNombre().trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El nombre es obligatorio\"}")
                        .build();   
            }
            
            if (user.getCorreo() == null || user.getCorreo().trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El correo es obligatorio\"}")
                        .build();
            }
            
            if (user.getContraseña() == null || user.getContraseña().trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"La contraseña es obligatoria\"}")
                        .build();
            }
            
            // Verificar que el correo no exista
            User existente = controller.obtenerPorCorreo(user.getCorreo());
            if (existente != null) {
                return Response.status(Response.Status.CONFLICT)
                        .entity("{\"error\": \"El correo ya está registrado\"}")
                        .build();
            }
            
            boolean creado = controller.crear(user);
            
            if (creado) {
                return Response.status(Response.Status.CREATED)
                        .entity(user)
                        .build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo crear el usuario\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * PUT /api/users/{id}
     * Actualizar un usuario
     */
    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") int id, User user) {
        try {
            User existente = controller.obtenerPorId(id);
            if (existente == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Usuario no encontrado\"}")
                        .build();
            }
            
            // Validaciones
            if (user.getNombre() == null || user.getNombre().trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El nombre es obligatorio\"}")
                        .build();
            }
            
            if (user.getCorreo() == null || user.getCorreo().trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El correo es obligatorio\"}")
                        .build();
            }
            
            user.setId(id);
            boolean actualizado = controller.actualizar(user);
            
            if (actualizado) {
                return Response.ok(user).build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo actualizar el usuario\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * DELETE /api/users/{id}
     * Eliminar un usuario
     */
    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") int id) {
        try {
            User user = controller.obtenerPorId(id);
            if (user == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Usuario no encontrado\"}")
                        .build();
            }
            
            boolean eliminado = controller.eliminar(id);
            
            if (eliminado) {
                return Response.ok()
                        .entity("{\"mensaje\": \"Usuario eliminado correctamente\"}")
                        .build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo eliminar el usuario\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
}