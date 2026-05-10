package com.example.sge.service;


import com.example.sge.model.Filiere;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class FiliereService {

    private final List<Filiere> filieres = new ArrayList<>();
    private final AtomicLong compteur = new AtomicLong(1);


    public Filiere ajouter (Filiere f ){
        f.setId(compteur.getAndIncrement());
        filieres.add(f);
        return f;
    }

    public List <Filiere> listerTous(){
        return Collections.unmodifiableList(filieres);
    }

    public Optional<Filiere> trouverParId(Long id) {
        return filieres.stream()
                .filter(f -> f.getId().equals(id))
                .findFirst();
    }

    public void supprimer(Long id){
        filieres.removeIf(f -> f.getId().equals(id));
    }
}