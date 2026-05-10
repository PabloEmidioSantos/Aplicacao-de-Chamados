package com.pablo.AplicacaoChamados.service;

import com.pablo.AplicacaoChamados.model.Chamado;
import com.pablo.AplicacaoChamados.repository.ChamadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChamadoService {

    @Autowired
    private ChamadoRepository repository;

    public Chamado salvar(Chamado chamado) {
        chamado.setStatus("ABERTO"); // padrão inicial
        return repository.save(chamado);
    }

    public List<Chamado> listarTodos() {
        return repository.findAll();
    }
}