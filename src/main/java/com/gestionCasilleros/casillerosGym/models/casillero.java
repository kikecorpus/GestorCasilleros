package com.gestionCasilleros.casillerosGym.models;


import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigInteger;
@Entity()
@Table(name = "Persona")

@Data
public class casillero {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_casillero")
    BigInteger  id_casillero;

    Integer numero_casillero;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_actual")
    estado_actual estado_actual;
}
