package com.example.clientes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.clientes.model.Cliente;
import com.example.clientes.repository.ClienteRepository;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    
    @Autowired
    private ClienteRepository clienteRepository;

    @GetMapping("/lista")
    public List<Cliente> lista() {

        return clienteRepository.findAll();
    }

    @PostMapping("/criar")
    public Cliente criar(@RequestBody Cliente cliente) {

        return clienteRepository.save(cliente);
    }

    @GetMapping("/buscaPorCpf/{cpf}")
    public Cliente buscaPorCpf(@PathVariable("cpf") String cpf) {

        return clienteRepository.findByCpf(cpf);
    }

    @GetMapping("/buscaPorNome/{nome}")
    public Cliente buscaPorNome(@PathVariable("nome") String nome) {

        return clienteRepository.findByNome(nome);
    }

}
