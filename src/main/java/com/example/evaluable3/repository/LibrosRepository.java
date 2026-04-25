package com.example.evaluable3.repository;

import com.example.evaluable3.model.Libros;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibrosRepository extends JpaRepository <Libros, Integer> {
}
