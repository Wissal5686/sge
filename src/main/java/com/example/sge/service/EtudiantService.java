package com.example.sge.service;

import com.example.sge.event.InscriptionEvent;
import com.example.sge.model.Etudiant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class EtudiantService {

    private final List<Etudiant> etudiants = new ArrayList<>();
    private final AtomicLong compteur = new AtomicLong(1);

    @Autowired
    private ApplicationEventPublisher publisher;

    public Etudiant ajouter(Etudiant e) {
        e.setId(compteur.getAndIncrement());
        etudiants.add(e);

        if (e.getFiliere() != null) {
            publisher.publishEvent(
                    new InscriptionEvent(this,
                            e.getNom() + " " + e.getPrenom(),
                            e.getFiliere().getNom()));
        }
        return e;
    }

    public List<Etudiant> listerTous() {
        return Collections.unmodifiableList(etudiants);
    }

    public Optional<Etudiant> trouverParId(Long id) {
        return etudiants.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }

    public void supprimer(Long id) {
        etudiants.removeIf(e -> e.getId().equals(id));
    }

    public List<Etudiant> rechercherParNom(String nom) {
        return etudiants.stream()
                .filter(e -> e.getNom()
                        .toLowerCase()
                        .contains(nom.toLowerCase()))
                .collect(Collectors.toList());
    }
}