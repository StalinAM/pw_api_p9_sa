package uce.edu.ec.api.domain;

import java.time.LocalDate;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculo")
@SequenceGenerator(name = "vehivulo_seq", sequenceName = "vehiculo_secuencia", allocationSize = 1)
public class Vehiculo extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public String marca;
    public String chasis;
    public String modelo;

    public LocalDate fechaMatricula;
    public LocalDate fechaFabricacion;

}
