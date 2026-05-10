package com.example.sge.service;

import com.example.sge.model.module;
import com.example.sge.repository.ModuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class moduleService {

    @Autowired
    private ModuleRepository moduleRepository;

    public Module ajouter(Module m) {
        return moduleRepository.save(m);
    }

    public List<Module> listerTous() {
        return moduleRepository.findAll();
    }

    public void supprimer(Long id) {
        moduleRepository.deleteById(id);
    }

    public Module modifier(Long id, module m) {
        return moduleRepository.findById(id)
                .map(existing -> {
                    existing.setNom(m.getNom());
                    existing.setCode(m.getCode());
                    existing.setCoefficient(m.getCoefficient());
                    existing.setFiliere(m.getFiliere());
                    return moduleRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Module non trouvé avec id " + id));
    }
}
