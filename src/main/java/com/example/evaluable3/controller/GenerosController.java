package com.example.evaluable3.controller;

import com.example.evaluable3.model.Generos;
import com.example.evaluable3.service.GenerosService;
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
@RequestMapping("api/generos") //inicio de nuestras consultas
public class GenerosController {

    // =>Esto permite realizar una inicialización automatica sin la necesidad de generar un constructor en la clase
    @Autowired private GenerosService generosService;
    @GetMapping("/allGeneros")
    public ResponseEntity<?> obtenerTodosGeneros () {
        List<Generos> listaGeneros = generosService.allGeneros();
        Map<String,Object> response = new HashMap<>();
        response.put("code",1);
        response.put("message", "Se ha encontrado la lista de generos");
        response.put("data", listaGeneros);
        response.put("size",listaGeneros.size());
        return ResponseEntity.status(200).body(response);
    }

    @GetMapping ("/generosById/{id}")
    public  ResponseEntity<?> generosPorId(@PathVariable int id) {
        Map<String,Object> response = new HashMap<>();
        try {
            Optional <Generos> generos = generosService.generosById(id);
            if (generos.isPresent()){
                response.put("code", 1);
                response.put("message", "Genero encontrado con exito");
                response.put("data", generos.get());
            } else {
                response.put("code", 2);
                response.put("message", "Genero no encontrado");
                response.put("data", null);
            }
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (Exception e) {
            response.put("code", 3);
            response.put("message", "ERROR - En el endpoin");
            response.put("data", e.getMessage());
            return  ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(response);
        }
    }

    @PostMapping ("/addGenero")
    public ResponseEntity <?> addGeneros (@RequestBody Generos generos){
        Map<String,Object> response = new HashMap<>();
        try {
            Generos generoNuevo = generosService.addGeneros(generos) ;
            response.put("code", 1);
            response.put("message","Genero creado con exito");
            response.put("data",generoNuevo);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }catch (DataIntegrityViolationException e) {
            response.put("code", 3);
            response.put("message","Genero creado con exito");
            response.put("data", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(response);
        }
    }

    @DeleteMapping("deleteGeneros/{id}")
    public ResponseEntity <?> deleteGeneros (@PathVariable int id){
        Map<String,Object> response = new HashMap<>();
        Optional <Generos> generosEliminado = generosService.generosById(id);
        try {
            if (generosService.deleteGenerosById(id) == true) {
                response.put("code",1);
                response.put("messege", "Genero eliminado con exito");
                response.put("data", generosEliminado.get());
                return  ResponseEntity.status(HttpStatus.OK).body(response);
            }else {
                response.put("code", 2);
                response.put("message", "Genero no encontrado para eliminar");
                response.put("data", null);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        }catch (Exception e) {
            response.put("code", 3);
            response.put("message", "ERROR - En el endpoint");
            response.put("data", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping ("/updateGenero/{id}")
    public  ResponseEntity <?> updateGeneros (@PathVariable int id, @RequestParam String nombre) {
        Map <String,Object> response = new HashMap<>();
        Generos generos = generosService.updateGeneros(id,nombre);
        response.put("code", 1);
        response.put("message", "Genero actualizado con exito");
        response.put("data", generos);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
