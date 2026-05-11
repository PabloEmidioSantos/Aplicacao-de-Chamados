package com.pablo.AplicacaoChamados.controller;

import com.pablo.AplicacaoChamados.model.Chamado;
import com.pablo.AplicacaoChamados.service.ChamadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chamados")
@CrossOrigin("*")
public class ChamadoController {

    @Autowired
    private ChamadoService service;

    // CREATE (vem do HTML)
    @PostMapping
    public Chamado criar(@RequestBody Chamado chamado) {
        return service.salvar(chamado);
    }

    // READ (listar chamados)
    @GetMapping
    public List<Chamado> listar() {
        return service.listarTodos();
    }
}