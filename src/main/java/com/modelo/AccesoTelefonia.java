package com.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "AccesoTelefonia")
public class AccesoTelefonia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAccesoTelefonia")
    private Long idAccesoTelefonia;

    @ManyToOne(cascade = CascadeType.REFRESH)
    @JoinColumn(name = "idProvincia", foreignKey = @ForeignKey(name = "FK_telefonia_provincia"), nullable = false)
    private Provincia provincia;

    @ManyToOne(cascade = CascadeType.REFRESH)
    @JoinColumn(name = "idTiempo", foreignKey = @ForeignKey(name = "FK_telefonia_tiempo"), nullable = false)
    private Tiempo tiempo;

    private Integer hogares;
    private Integer comercial;
    private Integer gobierno;
    private Integer otros;
    private Integer total;

    // Constructores
    public AccesoTelefonia() {}

    // Getters y Setters... (Omitidos por brevedad, recordá generarlos)
}