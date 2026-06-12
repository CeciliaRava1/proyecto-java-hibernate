package com.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "AccesoTelevision")
public class AccesoTelevision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAccesoTelevision")
    private Long idAccesoTelevision;

    @ManyToOne(cascade = CascadeType.REFRESH)
    @JoinColumn(name = "idProvincia", foreignKey = @ForeignKey(name = "FK_television_provincia"), nullable = false)
    private Provincia provincia;

    @ManyToOne(cascade = CascadeType.REFRESH)
    @JoinColumn(name = "idTiempo", foreignKey = @ForeignKey(name = "FK_television_tiempo"), nullable = false)
    private Tiempo tiempo;

    @Column(name = "accesosTvSuscripcion")
    private Integer accesosTvSuscripcion;

    // Constructores
    public AccesoTelevision() {}

    // Getters y Setters... (Omitidos por brevedad, recordá generarlos)
}