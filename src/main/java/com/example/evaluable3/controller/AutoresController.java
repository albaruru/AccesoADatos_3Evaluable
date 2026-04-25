package com.example.evaluable3.controller;

import com.example.evaluable3.model.Autores;
import com.example.evaluable3.service.AutoresService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController // permite hacer la busqueda en las tablas
@RequestMapping("api/autores") //inicio de nuestras consultas
public class AutoresController {

    // =>Esto permite realizar una inicialización automatica sin la necesidad de generar un constructor en la clase
    @Autowired private AutoresService autoresService;
    @GetMapping("/allAutores")
    public ResponseEntity <?> obtenerTodosAutores () {
        List<Autores> listaAutores = autoresService.allAutores();
        Map<String,Object> response = new HashMap<>();
        response.put("code", 1);
        response.put("message", "Se ha encontrado la lista de autores");
        response.put("data", listaAutores);
        response.put("size", listaAutores.size());
        return ResponseEntity.status(200).body(response);
    }

    @GetMapping("/autorById/{id}")
    public ResponseEntity <?> autorPorId(@PathVariable int id){
        Map<String,Object> response = new HashMap<>();
        try {
            Optional <Autores> autores = autoresService.autoresById(id);
            if(autores.isPresent()) {
                response.put("code", 1);
                response.put("message", "Autor encontrado con exito");
                response.put("data", autores.get());
            } else {
                response.put("code", 2);
                response.put("message", "Autor no encontrado");
                response.put("data", null);
            }
            return ResponseEntity.status(HttpStatus.OK).body(response); // 200 ES LO MISMO QUE (HttpStatus.OK) 200 es que todo ha salido bien
        } catch (Exception e) {
            response.put("code", 3);
            response.put("message","ERROR - En el endpoint");
            response.put("data",e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(response);
        }
    }

    @PostMapping("/addAutor")
    public ResponseEntity <?> addAutores(@RequestBody Autores autores){
        Map<String,Object> response = new HashMap<>();
        try {
            Autores autoresNuevos = autoresService.addAutores(autores);
            response.put("code", 1);
            response.put("message","Autor creado con exito");
            response.put("data",autoresNuevos);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }catch (DataIntegrityViolationException e) {
            response.put("code", 3);
            response.put("message","ERROR - Autor duplicado");
            response.put("data",e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(response);
        }
    }

    @DeleteMapping("/deleteAutores/{id}")
    public ResponseEntity <?> deleteAutores (@PathVariable int id){
        Map<String,Object> response = new HashMap<>();
        Optional <Autores> autorEliminado = autoresService.autoresById(id);
        try {
            if (autoresService.deleteAutoresById(id) == true){
                response.put("code", 1);
                response.put("message", "Autor eliminado con exito");
                response.put("data", autorEliminado.get());
                return ResponseEntity.status(200).body(response);
            }else{
                response.put("code", 2);
                response.put("message", "Autor no encontrado para eliminar");
                response.put("data", null);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        }catch (Exception e){
            response.put("code", 3);
            response.put("message", "ERROR - En el endpoint");
            response.put("data", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/updateAutor/{id}")
    public ResponseEntity <?> updateAutores (@PathVariable int id, @RequestParam String nombre) {
        Map<String,Object> response = new HashMap<>();
        Autores autores = autoresService.updateAutores(id,nombre);
        response.put("code", 1);
        response.put("message", "Autor actualizado con exito");
        response.put("data", autores);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
