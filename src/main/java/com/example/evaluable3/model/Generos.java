package com.example.evaluable3.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table (name = "generos")

public class Generos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_genero;

    @Column
    private String nombre_genero;

    @OneToMany (mappedBy = "generos")
    @JsonManagedReference("libros-generos")
    private List<Libros> librosPorGenero;

}
