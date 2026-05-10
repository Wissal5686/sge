package com.example.sge.controller;

import com.example.sge.model.Etudiant;
import com.example.sge.service.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/etudiants")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @PostMapping
    public ResponseEntity<Etudiant> ajouter(
            @RequestBody Etudiant e) {
        return ResponseEntity
                .status(201)
                .body(etudiantService.ajouter(e));
    }

    @GetMapping
    public ResponseEntity<List<Etudiant>> listerTous() {
        return ResponseEntity.ok(etudiantService.listerTous());
    }

    @GetMapping("/recherche")
    public ResponseEntity<List<Etudiant>> rechercher(
            @RequestParam String nom) {
        return ResponseEntity.ok(
                etudiantService.rechercherParNom(nom));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(
            @PathVariable Long id) {
        etudiantService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}