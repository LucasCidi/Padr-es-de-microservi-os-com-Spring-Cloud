package com.example.pecas.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.pecas.model.Peca;
import com.example.pecas.repository.PecaRepository;

@RestController
@RequestMapping("/pecas")
public class PecaController {
    
    @Autowired
    public PecaRepository pecaRepository;

    @PostMapping("/criar")
    public Peca criar(@RequestBody Peca peca) {

        return pecaRepository.save(peca);
    }

    @GetMapping("/lista")
    public List<Peca> listaPecas() {
        
        return pecaRepository.findAll();
    }

    @GetMapping("/buscaPorId/{id}")
    public Optional<Peca> buscaPorId(@PathVariable("id") Long id) {

        return pecaRepository.findById(id);
    }

    @GetMapping("/buscaPorNome/{nome}")
    public List<Peca> buscaNome(@PathVariable("nome") String nome) {

        return pecaRepository.findByNomeContainingIgnoreCase(nome);
    }
    
}
