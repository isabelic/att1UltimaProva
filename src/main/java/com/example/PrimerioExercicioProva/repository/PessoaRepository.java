package com.example.PrimerioExercicioProva.repository;

import com.example.PrimerioExercicioProva.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PessoaRepository  extends JpaRepository<Pessoa, Long> {
boolean existsByNome(String nome);
}
