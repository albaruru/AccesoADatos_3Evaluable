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
@Table(name = "autores")

public class Autores {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_autor;

    @Column
    private String nombre_autor;

    @OneToMany (mappedBy = "autores")
    @JsonManagedReference("libros-autores")
    private List <Libros> librosPorAutor;
}
