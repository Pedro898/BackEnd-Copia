package br.itb.projeto.logym.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.itb.projeto.logym.model.entity.Academia;

public interface AcademiaRepository extends JpaRepository<Academia, Long> {

}