package com.smartmenux.rest;

import com.smartmenux.controller.PlatilloController;
import com.smartmenux.model.Platillo;
import java.util.List;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 * Endpoints REST para gestionar platillos
 * Base URL: http://localhost:8080/smartmenux/api/platillos
 */
@Path("/platillos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PlatilloRest {
    
    private PlatilloController controller = new PlatilloController();
    
    /**
     * GET /api/platillos
     * Obtener todos los platillos
     */
    @GET
    public Response obtenerTodos() {
        try {
            List<Platillo> platillos = controller.obtenerTodos();
            return Response.ok(platillos).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * GET /api/platillos/disponibles
     * Obtener platillos disponibles
     */
    @GET
    @Path("/disponibles")
    public Response obtenerDisponibles() {
        try {
            List<Platillo> platillos = controller.obtenerDisponibles();
            return Response.ok(platillos).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * GET /api/platillos/{id}
     * Obtener un platillo por ID
     */
    @GET
    @Path("/{id}")
    public Response obtenerPorId(@PathParam("id") int id) {
        try {
            Platillo platillo = controller.obtenerPorId(id);
            
            if (platillo != null) {
                return Response.ok(platillo).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Platillo no encontrado\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * POST /api/platillos
     * Crear un nuevo platillo
     */
    @POST
    public Response crear(Platillo platillo) {
        try {
            // Validaciones
            if (platillo.getNombre() == null || platillo.getNombre().trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El nombre es obligatorio\"}")
                        .build();
            }
            
            if (platillo.getPrecio() <= 0) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El precio debe ser mayor a 0\"}")
                        .build();
            }
            
            boolean creado = controller.crear(platillo);
            
            if (creado) {
                return Response.status(Response.Status.CREATED)
                        .entity(platillo)
                        .build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo crear el platillo\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * PUT /api/platillos/{id}
     * Actualizar un platillo
     */
    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") int id, Platillo platillo) {
        try {
            // Verificar que existe
            Platillo existente = controller.obtenerPorId(id);
            if (existente == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Platillo no encontrado\"}")
                        .build();
            }
            
            // Validaciones
            if (platillo.getNombre() == null || platillo.getNombre().trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El nombre es obligatorio\"}")
                        .build();
            }
            
            if (platillo.getPrecio() <= 0) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El precio debe ser mayor a 0\"}")
                        .build();
            }
            
            platillo.setId(id);
            boolean actualizado = controller.actualizar(platillo);
            
            if (actualizado) {
                return Response.ok(platillo).build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo actualizar el platillo\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * DELETE /api/platillos/{id}
     * Eliminar un platillo
     */
    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") int id) {
        try {
            // Verificar que existe
            Platillo platillo = controller.obtenerPorId(id);
            if (platillo == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Platillo no encontrado\"}")
                        .build();
            }
            
            boolean eliminado = controller.eliminar(id);
            
            if (eliminado) {
                return Response.ok()
                        .entity("{\"mensaje\": \"Platillo eliminado correctamente\"}")
                        .build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo eliminar el platillo\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
}