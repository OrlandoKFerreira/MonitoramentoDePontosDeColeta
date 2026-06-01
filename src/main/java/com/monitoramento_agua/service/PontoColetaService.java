package com.monitoramento_agua.service;

import com.monitoramento_agua.model.PontoColeta;
import com.monitoramento_agua.repository.PontoColetaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PontoColetaService {
    private final PontoColetaRepository repository;

    public PontoColetaService(PontoColetaRepository pontoColetaRepository) {
        this.repository = pontoColetaRepository;
    }

    // CREATE - Salvar um novo ponto
    public PontoColeta salvarPontoColeta(PontoColeta ponto) {
        return repository.save(ponto);
    }

    // READ - Listar todos os pontos
    public List<PontoColeta> listarTodosPontos() {
        return repository.findAll();
    }

    // READ - Buscar um ponto por ID
    public Optional<PontoColeta> buscarPontoPorId(Long id) {
        return repository.findById(id);
    }

    // UPDATE - Atualizar um ponto existente
    public PontoColeta atualizarPontoColeta(Long id, PontoColeta pontoAtualizado) {
        Optional<PontoColeta> ponto = repository.findById(id);
        if (ponto.isPresent()) {
            PontoColeta pontoExistente = ponto.get();
            
            if (pontoAtualizado.getTipoPonto() != null) {
                pontoExistente.setTipoPonto(pontoAtualizado.getTipoPonto());
            }
            if (pontoAtualizado.getLatitude() != null) {
                pontoExistente.setLatitude(pontoAtualizado.getLatitude());
            }
            if (pontoAtualizado.getLongitude() != null) {
                pontoExistente.setLongitude(pontoAtualizado.getLongitude());
            }
            if (pontoAtualizado.getSrid() != null) {
                pontoExistente.setSrid(pontoAtualizado.getSrid());
            }
            if (pontoAtualizado.getAltitude() != null) {
                pontoExistente.setAltitude(pontoAtualizado.getAltitude());
            }
            if (pontoAtualizado.getDataColeta() != null) {
                pontoExistente.setDataColeta(pontoAtualizado.getDataColeta());
            }
            if (pontoAtualizado.getResponsavelColeta() != null && !pontoAtualizado.getResponsavelColeta().isEmpty()) {
                pontoExistente.setResponsavelColeta(pontoAtualizado.getResponsavelColeta());
            }
            if (pontoAtualizado.getPh() != null) {
                pontoExistente.setPh(pontoAtualizado.getPh());
            }
            if (pontoAtualizado.getTemperatura() != null) {
                pontoExistente.setTemperatura(pontoAtualizado.getTemperatura());
            }
            if (pontoAtualizado.getTurbidez() != null) {
                pontoExistente.setTurbidez(pontoAtualizado.getTurbidez());
            }
            if (pontoAtualizado.getPresencaResiduos() != null && !pontoAtualizado.getPresencaResiduos().isEmpty()) {
                pontoExistente.setPresencaResiduos(pontoAtualizado.getPresencaResiduos());
            }
            if (pontoAtualizado.getCondicoesEntorno() != null && !pontoAtualizado.getCondicoesEntorno().isEmpty()) {
                pontoExistente.setCondicoesEntorno(pontoAtualizado.getCondicoesEntorno());
            }
            if (pontoAtualizado.getObservacoes() != null && !pontoAtualizado.getObservacoes().isEmpty()) {
                pontoExistente.setObservacoes(pontoAtualizado.getObservacoes());
            }

            return repository.save(pontoExistente);
        }
        return null;
    }

    // DELETE - Deletar um ponto por ID
    public void deletarPontoPorId(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        }
    }

    // Verificar se um ponto existe
    public boolean pontoColetaExiste(Long id) {
        return repository.existsById(id);
    }

    // Mantido por compatibilidade com chamadas antigas.
    public boolean pontoColetalExiste(Long id) {
        return repository.existsById(id);
    }

    // Obter quantidade de pontos
    public long contarPontos() {
        return repository.count();
    }
}
