package com.example.representantes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.representantes.model.Representante;

@Repository
public interface RepresentanteRepository extends JpaRepository<Representante, String> {
    Representante findByCpf(String cpf);

    Representante findByNome(String nome);
}
