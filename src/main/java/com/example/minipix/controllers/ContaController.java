package com.example.minipix.controllers;

import com.example.minipix.models.Conta;
import com.example.minipix.services.ContaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/contas")
public class ContaController {

    @Autowired
    private ContaService contaService;

    @GetMapping("/sample")
    public conta getContaSample(){
        return contaService.getContaSample();
    }

    @PostMapping
    public conta criarConta(@RequestBody Conta conta){
        return contaService.criarConta(conta);
    }

    @GetMapping("/list")
    public List<Conta> listarContas(){
        return contaService.listarContas();
    }
}
