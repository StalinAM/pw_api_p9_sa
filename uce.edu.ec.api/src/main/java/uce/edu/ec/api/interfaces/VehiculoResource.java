package uce.edu.ec.api.interfaces;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uce.edu.ec.api.application.VehiculoService;
import uce.edu.ec.api.domain.Vehiculo;

@Path("/vehiculos")
public class VehiculoResource {

    @Inject
    private VehiculoService vehiculoService;

    @POST
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    public Response agregar(Vehiculo vehiculo) {
        this.vehiculoService.agregarVehiculo(vehiculo);
        return Response.ok().build();
    }

    @DELETE
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response eliminar(@PathParam("id") Long id) {
        this.vehiculoService.eliminarVehiculo(id);
        return Response.ok().build();
    }
}
