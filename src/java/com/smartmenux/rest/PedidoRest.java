package com.smartmenux.rest;

import com.smartmenux.controller.PedidoController;
import com.smartmenux.model.Pedido;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 * Endpoints REST para gestionar pedidos
 * Base URL: http://localhost:8080/smartmenux/api/pedidos
 */
@Path("/pedidos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PedidoRest {
    
    private PedidoController controller = new PedidoController();
    
    /**
     * GET /api/pedidos
     * Obtener todos los pedidos (sin detalles)
     */
    @GET
    public Response obtenerTodos() {
        try {
            List<Pedido> pedidos = controller.obtenerTodos();
            return Response.ok(pedidos).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * GET /api/pedidos/{id}
     * Obtener un pedido completo con sus platillos
     */
    @GET
    @Path("/{id}")
    public Response obtenerPorId(@PathParam("id") int id) {
        try {
            Pedido pedido = controller.obtenerPorId(id);
            
            if (pedido != null) {
                return Response.ok(pedido).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Pedido no encontrado\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * GET /api/pedidos/estado/{estado}
     * Obtener pedidos por estado
     */
    @GET
    @Path("/estado/{estado}")
    public Response obtenerPorEstado(@PathParam("estado") String estado) {
        try {
            List<Pedido> pedidos = controller.obtenerPorEstado(estado);
            return Response.ok(pedidos).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * POST /api/pedidos
     * Crear un nuevo pedido con platillos
     */
    @POST
    public Response crear(Pedido pedido) {
        try {
            // Validaciones
            if (pedido.getMesa() <= 0) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El número de mesa es obligatorio\"}")
                        .build();
            }
            
            if (pedido.getIdUsuario() <= 0) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El usuario (mesero) es obligatorio\"}")
                        .build();
            }
            
            if (pedido.getPlatillos() == null || pedido.getPlatillos().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"Debe incluir al menos un platillo\"}")
                        .build();
            }
            
            // Establecer estado por defecto
            if (pedido.getEstado() == null || pedido.getEstado().trim().isEmpty()) {
                pedido.setEstado("pendiente");
            }
            
            boolean creado = controller.crear(pedido);
            
            if (creado) {
                // Obtener el pedido completo creado
                Pedido pedidoCreado = controller.obtenerPorId(pedido.getId());
                return Response.status(Response.Status.CREATED)
                        .entity(pedidoCreado)
                        .build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo crear el pedido\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * PUT /api/pedidos/{id}/estado
     * Actualizar el estado de un pedido
     */
    @PUT
    @Path("/{id}/estado")
    public Response actualizarEstado(@PathParam("id") int id, Map<String, String> body) {
        try {
            Pedido existente = controller.obtenerPorId(id);
            if (existente == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Pedido no encontrado\"}")
                        .build();
            }
            
            String nuevoEstado = body.get("estado");
            if (nuevoEstado == null || nuevoEstado.trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"El estado es obligatorio\"}")
                        .build();
            }
            
            // Validar que el estado sea válido
            String[] estadosValidos = {"pendiente", "en preparación", "listo", "entregado"};
            boolean esValido = false;
            for (String estadoValido : estadosValidos) {
                if (estadoValido.equalsIgnoreCase(nuevoEstado)) {
                    esValido = true;
                    nuevoEstado = estadoValido; // Usar el formato correcto
                    break;
                }
            }
            
            if (!esValido) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"Estado inválido. Debe ser: pendiente, en preparación, listo o entregado\"}")
                        .build();
            }
            
            boolean actualizado = controller.actualizarEstado(id, nuevoEstado);
            
            if (actualizado) {
                Pedido pedidoActualizado = controller.obtenerPorId(id);
                return Response.ok(pedidoActualizado).build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo actualizar el estado\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
    
    /**
     * DELETE /api/pedidos/{id}
     * Eliminar un pedido
     */
    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") int id) {
        try {
            Pedido pedido = controller.obtenerPorId(id);
            if (pedido == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Pedido no encontrado\"}")
                        .build();
            }
            
            boolean eliminado = controller.eliminar(id);
            
            if (eliminado) {
                Map<String, String> respuesta = new HashMap<>();
                respuesta.put("mensaje", "Pedido eli    minado correctamente");
                return Response.ok(respuesta).build();
            } else {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"error\": \"No se pudo eliminar el pedido\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        }
    }
}