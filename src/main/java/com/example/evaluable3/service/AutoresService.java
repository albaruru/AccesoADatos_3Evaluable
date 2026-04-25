package com.example.evaluable3.service;

import com.example.evaluable3.model.Autores;
import com.example.evaluable3.repository.AutoresRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service //para indicar que es un servicio
public class AutoresService {
    // =>Esto permite realizar una inicialización automatica sin la necesidad de generar un constructor en la clase
    @Autowired private AutoresRepository autoresRepository;

    public List<Autores> allAutores() {
        return autoresRepository.findAll();
    }

    public Optional <Autores> autoresById(Integer id) {
        return autoresRepository.findById(id);
    }

    public Autores addAutores (Autores autoresNuevos){
        return autoresRepository.save(autoresNuevos);
    }

    public boolean deleteAutoresById (Integer id){
        if (autoresById(id).isPresent()){
            autoresRepository.deleteById(id);
            return true;
        }return false;
    }

    public Autores updateAutores (Integer id, String nombre) {
        Optional <Autores> autoresOptional = autoresById(id);
        if(autoresOptional.isPresent()){
            Autores autores = autoresOptional.get();
            autores.setNombre_autor(nombre);
            return autoresRepository.save(autores);
        }else{
            return null;
        }
    }

}
