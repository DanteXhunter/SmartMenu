package com.smartmenux.rest;

import com.smartmenux.controller.InventarioController;
import com.smartmenux.model.Inventario;
import java.util.List;
import java.util.Map;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 * Endpoints REST para gestionar inventario
 * Base URL: http://localhost:8080/smartmenux/api/inventario
 */
@Path("/inventario")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class InventarioRest {
    
    private InventarioController controller = new InventarioController();
    
    /**
     * GET /api/inventario
     * Obtener todos los insumos
     */
    @GET
    public Response obtenerTodos() {
        try {
            List<Inventario> insumos = controller.obtenerTodos();
            return Response.ok(insumos).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * GET /api/inventario/{id}
     * Obtener un insumo por ID
     */
    @GET
    @Path("/{id}")
    public Response obtenerPorId(@PathParam("id") int id) {
        try {
            Inventario insumo = controller.obtenerPorId(id);
            
            if (insumo != null) {
                return Response.ok(insumo).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Insumo no encontrado\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * POST /api/inventario
     * Crear un nuevo insumo
     */
    @POST
    public Response crear(Inventario insumo) {
        try {
            if (insumo.getNombreInsumo() == null || insumo.getNombreInsumo().trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El nombre del insumo es obligatorio\"}")
                        .build();
            }
            
            if (insumo.getUnidad() == null || insumo.getUnidad().trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"La unidad es obligatoria\"}")
                        .build();
            }
            
            boolean creado = controller.crear(insumo);
            
            if (creado) {
                return Response.status(Response.Status.CREATED)
                        .entity(insumo)
                        .build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo crear el insumo\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * PUT /api/inventario/{id}
     * Actualizar un insumo
     */
    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") int id, Inventario insumo) {
        try {
            Inventario existente = controller.obtenerPorId(id);
            if (existente == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Insumo no encontrado\"}")
                        .build();
            }
            
            if (insumo.getNombreInsumo() == null || insumo.getNombreInsumo().trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El nombre del insumo es obligatorio\"}")
                        .build();
            }
            
            insumo.setId(id);
            boolean actualizado = controller.actualizar(insumo);
            
            if (actualizado) {
                return Response.ok(insumo).build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo actualizar el insumo\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * PUT /api/inventario/{id}/cantidad
     * Actualizar cantidad de un insumo (sumar o restar)
     */
    @PUT
    @Path("/{id}/cantidad")
    public Response actualizarCantidad(@PathParam("id") int id, Map<String, Integer> body) {
        try {
            Inventario existente = controller.obtenerPorId(id);
            if (existente == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Insumo no encontrado\"}")
                        .build();
            }
            
            Integer cambio = body.get("cantidad");
            if (cambio == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"La cantidad es obligatoria\"}")
                        .build();
            }
            
            boolean actualizado = controller.actualizarCantidad(id, cambio);
            
            if (actualizado) {
                Inventario insumoActualizado = controller.obtenerPorId(id);
                return Response.ok(insumoActualizado).build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo actualizar la cantidad\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * DELETE /api/inventario/{id}
     * Eliminar un insumo
     */
    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") int id) {
        try {
            Inventario insumo = controller.obtenerPorId(id);
            if (insumo == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Insumo no encontrado\"}")
                        .build();
            }
            
            boolean eliminado = controller.eliminar(id);
            
            if (eliminado) {
                return Response.ok()
                        .entity("{\"mensaje\": \"Insumo eliminado correctamente\"}")
                        .build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo eliminar el insumo\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
}