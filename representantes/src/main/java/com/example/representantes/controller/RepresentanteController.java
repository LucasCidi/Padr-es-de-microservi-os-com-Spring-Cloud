package com.example.representantes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.representantes.model.Representante;
import com.example.representantes.repository.RepresentanteRepository;

@RestController
@RequestMapping("/representantes")
public class RepresentanteController {
    
    @Autowired
    private RepresentanteRepository representanteRepository;

    @GetMapping("/lista")
    public List<Representante> lista() {
        
        return representanteRepository.findAll();
    }

    @PostMapping("/criar")
    public Representante criar(@RequestBody Representante representante) {

        return representanteRepository.save(representante);
    }

    @GetMapping("/buscaPorNome")
    public Representante buscaPorNome(@PathVariable("nome") String nome) {

        return representanteRepository.findByNome(nome);
    }

    @GetMapping("/buscaPorCpf")
    public Representante buscaPorCpf(@PathVariable("cpf") String cpf) {

        return representanteRepository.findByCpf(cpf);
    }
}
