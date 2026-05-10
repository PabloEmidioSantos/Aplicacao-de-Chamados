package com.pablo.AplicacaoChamados.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pablo.AplicacaoChamados.model.Chamado;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {

}