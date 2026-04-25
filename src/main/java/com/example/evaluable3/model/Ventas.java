package com.example.evaluable3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table (name = "ventas")

public class Ventas {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id_ventas;

    @Column
    private Integer id_libro;

    @Column
    private Date fecha_venta;

    @Column
    private Integer cantidad_vendida;

    @Column
    private BigDecimal precio_unitario;


}
