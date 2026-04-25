package com.example.evaluable3.service;

import com.example.evaluable3.model.Generos;
import com.example.evaluable3.repository.GenerosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GenerosService {
    // =>Esto permite realizar una inicialización automatica sin la necesidad de generar un constructor en la clase
    @Autowired private GenerosRepository generosRepository;

    public List<Generos> allGeneros(){
        return generosRepository.findAll();
    }

    public Optional<Generos>  generosById (Integer id){
        return  generosRepository.findById(id);
    }

    public Generos addGeneros (Generos generoNuevo){
        return generosRepository.save(generoNuevo);
    }

    public boolean deleteGenerosById (Integer id) {
        if (generosById(id).isPresent()){
            generosRepository.deleteById(id);
            return true;
        } return false;
    }

    public Generos updateGeneros (Integer id, String nombre) {
        Optional <Generos> generosOptional = generosById(id);
        if (generosOptional.isPresent()) {
            Generos generos = generosOptional.get();
            generos.setNombre_genero(nombre);
            return generosRepository.save(generos);
        } else {
            return  null;
        }
    }

}
