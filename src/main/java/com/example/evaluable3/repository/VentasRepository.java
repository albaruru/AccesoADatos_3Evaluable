package com.example.evaluable3.repository;

import com.example.evaluable3.model.Ventas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentasRepository extends JpaRepository <Ventas, Integer> {
}
