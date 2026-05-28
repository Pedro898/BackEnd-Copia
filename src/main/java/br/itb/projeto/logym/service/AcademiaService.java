package br.itb.projeto.logym.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.itb.projeto.logym.model.entity.Academia;
import br.itb.projeto.logym.repository.AcademiaRepository;

@Service
public class AcademiaService {

    @Autowired
    private AcademiaRepository academiaRepository;

    public List<Academia> findAll() {
        return academiaRepository.findAll();
    }

    public Academia save(Academia academia) {
        return academiaRepository.save(academia);
    }
}