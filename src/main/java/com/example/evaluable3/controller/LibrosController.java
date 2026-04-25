package com.example.evaluable3.controller;


import com.example.evaluable3.model.Libros;
import com.example.evaluable3.service.AutoresService;
import com.example.evaluable3.service.GenerosService;
import com.example.evaluable3.service.LibrosService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("api/libros")
public class LibrosController {
    @Autowired private LibrosService librosService;
    @Autowired private AutoresService autoresService;
    @Autowired private GenerosService generosService;

    @GetMapping("/allLibros")
    public ResponseEntity <?> allLibros (){
        Map<String,Object> response = new HashMap<>();
        List<Libros> listaLibros = librosService.allLibros();
        response.put("code", 1);
        response.put("message", "Lista de libros encontra con exito");
        response.put("data", listaLibros);
        response.put("size", listaLibros.size());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping ("/librosById/{id}")
    public ResponseEntity <?> librosById (@PathVariable Integer id) {
        Map<String,Object> response = new HashMap<>();
        Optional <Libros> librosOptional = librosService.librosById(id);
        try {
            if (librosOptional.isPresent()) {
                response.put("code", 1);
                response.put("message", "El libro se ha encontrado con exito");
                response.put("data", librosOptional.get());
                return ResponseEntity.status(HttpStatus.OK).body(response);
            } else {
                response.put("code", 2);
                response.put("message", "El libro no se ha podido encontrar");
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

    @PostMapping ("/addLibros")
    public ResponseEntity <?> addLibros (@RequestBody Libros librosNuevos, @RequestParam Integer idAutor, @RequestParam Integer idGenero){
        Map<String,Object> response = new HashMap<>();
        try {
            Libros libros = librosService.addLibros(librosNuevos, idAutor, idGenero); //creamos el libro con toda la informacion que le pasamos en la BBDD
            response.put("code", 1);
            response.put("message", "El libro se ha registrado con exito");
            response.put("data", libros); //se pone el nuevo libro creado
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }catch (DataIntegrityViolationException e){
            response.put("code", 3);
            response.put("message", "ERROR - En el endpoint");
            response.put("data", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @DeleteMapping ("/deleteLibro/{id}")
    public ResponseEntity <?> deleteLibros (@PathVariable Integer id){
        Map<String,Object> response = new HashMap<>();
        Optional <Libros> librosOptional = librosService.librosById(id);
        try {
            if (librosService.deleteLibros(id) == true) {
                response.put("code", 1);
                response.put("message", "El libro se ha eliminado con exito");
                response.put("data", librosOptional.get());
                return ResponseEntity.status(HttpStatus.OK).body(response);
            } else {
                response.put("code", 2);
                response.put("message", "El libro no se ha podido eliminar");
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

    @PutMapping("/updateLibros/")
    public ResponseEntity <?>  updateLibros (@RequestParam Integer id_libro, @RequestParam String tituloNuevo, @RequestParam Integer idAutor, @RequestParam Integer idGenero, @RequestParam Integer añoPubliNuevo) {
        Map<String, Object> response = new HashMap<>();
        Libros libros = librosService.updateLibros(id_libro, tituloNuevo, idAutor, idGenero, añoPubliNuevo);
        response.put("code", 1);
        response.put("message", "El libro se ha actualizado con exito");
        response.put("data", libros);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
