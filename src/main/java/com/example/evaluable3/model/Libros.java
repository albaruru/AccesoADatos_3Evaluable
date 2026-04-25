package com.example.evaluable3.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table (name = "libros")

public class Libros {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id_libro;

    @Column
    private String titulo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn (name = "id_autor")
    @JsonBackReference("libros-autores")
    private Autores autores;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "id_genero")
    @JsonBackReference ("libros-generos")
    private Generos generos;

    @Column
    private Integer año_publicacion;
}
