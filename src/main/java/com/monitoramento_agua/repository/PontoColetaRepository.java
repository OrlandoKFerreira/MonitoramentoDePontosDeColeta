package com.monitoramento_agua.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.monitoramento_agua.model.PontoColeta;

public interface PontoColetaRepository extends JpaRepository<PontoColeta, Long> {
    
}