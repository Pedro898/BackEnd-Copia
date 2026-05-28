package br.itb.projeto.logym.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.itb.projeto.logym.model.entity.Academia;
import br.itb.projeto.logym.service.AcademiaService;

@RestController
@RequestMapping("/academias")
@CrossOrigin(origins = "*")
public class AcademiaController {

    @Autowired
    private AcademiaService academiaService;

    @GetMapping
    public ResponseEntity<List<Academia>> findAll() {
        return ResponseEntity.ok(academiaService.findAll());
    }

    @PostMapping
    public ResponseEntity<Academia> save(@RequestBody Academia academia) {
        return ResponseEntity.ok(academiaService.save(academia));
    }
}