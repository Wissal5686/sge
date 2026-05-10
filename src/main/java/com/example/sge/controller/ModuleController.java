package com.example.sge.controller;

import com.example.sge.model.module;
import com.example.sge.service.moduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/modules")
public class ModuleController {

    @Autowired
    private moduleService moduleService;

    @PostMapping
    public ResponseEntity<Module> ajouter(@RequestBody Module m) {
        return ResponseEntity.status(201).body(moduleService.ajouter(m));
    }

    @GetMapping
    public ResponseEntity<List<Module>> listerTous() {
        return ResponseEntity.ok(moduleService.listerTous());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Module> modifier(@PathVariable Long id, @RequestBody Module m) {
        return ResponseEntity.ok(moduleService.modifier(id, m));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        moduleService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
