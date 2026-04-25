package com.example.evaluable3.service;

import com.example.evaluable3.model.Autores;
import com.example.evaluable3.model.Generos;
import com.example.evaluable3.model.Libros;
import com.example.evaluable3.repository.AutoresRepository;
import com.example.evaluable3.repository.GenerosRepository;
import com.example.evaluable3.repository.LibrosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service//para indicar que es un servicio
public class LibrosService {
    // =>Esto permite realizar una inicialización automatica sin la necesidad de generar un constructor en la clase
    @Autowired private LibrosRepository librosRepository;
    @Autowired private AutoresRepository autoresRepository;
    @Autowired private GenerosRepository generosRepository;

    public List<Libros> allLibros (){
        return librosRepository.findAll();
    }

    public Optional <Libros> librosById (Integer id) {
        return librosRepository.findById(id);
    }

    public Libros addLibros (Libros librosNuevos, Integer idAutor, Integer idGenero){
        Optional <Autores> autoresOptional = autoresRepository.findById(idAutor);
        Optional <Generos> generosOptional = generosRepository.findById(idGenero);
        if (autoresOptional.isPresent() && generosOptional.isPresent()){
            Autores autoresLibro = autoresOptional.get();
            Generos generosLibro = generosOptional.get();
            librosNuevos.setAutores(autoresLibro);
            librosNuevos.setGeneros(generosLibro);
            return librosRepository.save(librosNuevos);
        }
        return null;
    }

    public boolean deleteLibros (Integer id) {
        if (librosById(id).isPresent()) {
            librosRepository.deleteById(id);
            return true;
        } return false;
    }

   public Libros updateLibros (Integer id_libro, String tituloNuevo, Integer idAutor, Integer idGenero, Integer añoPubliNuevo){
        Optional <Libros> librosOptional = librosById(id_libro);
        Optional <Autores> autoresOptional = autoresRepository.findById(idAutor);
        Optional <Generos> generosOptional = generosRepository.findById(idGenero);
        if (librosOptional.isPresent() && autoresOptional.isPresent() && generosOptional.isPresent()){
            Libros libros = librosOptional.get();
            Autores autoresUpdate = autoresOptional.get();
            Generos generosUpdate = generosOptional.get();
            libros.setTitulo(tituloNuevo);
            libros.setAutores(autoresUpdate);
            libros.setGeneros(generosUpdate);
            libros.setAño_publicacion(añoPubliNuevo);

           return librosRepository.save(libros);
        } else {
            return null;
        }
   }
}
