package com.example.sge.repository;

import com.example.sge.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    List<Etudiant> findByGroupe(String groupe);
    List<Etudiant> findByNomContainingIgnoreCase(String nom);
    List<Etudiant> findByMoyenneGreaterThanEqual(double seuil);
}
