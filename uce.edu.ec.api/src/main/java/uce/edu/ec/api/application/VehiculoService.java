package uce.edu.ec.api.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.ec.api.domain.Vehiculo;
import uce.edu.ec.api.infraestrucutre.VehiculoRepository;

@ApplicationScoped
public class VehiculoService {

    @Inject
    VehiculoRepository vehiculoRepository;

    public void agregarVehiculo(Vehiculo vehiculo) {
        this.vehiculoRepository.persist(vehiculo);
    }

    public void eliminarVehiculo(Long id) {
        this.vehiculoRepository.deleteById(id);
    }
}
