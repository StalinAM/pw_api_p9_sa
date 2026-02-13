package uce.edu.ec.api.representation;

import java.time.LocalDate;

public class VehiculoRepresentation {
    public Long id;
    public String marca;
    public String chasis;
    public String modelo;

    public LocalDate fechaMatricula;
    public LocalDate fechaFabricacion;
}
