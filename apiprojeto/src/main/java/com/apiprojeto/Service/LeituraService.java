package com.apiprojeto.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apiprojeto.Entity.Leitura;
import com.apiprojeto.Repository.LeituraRepository;

@Service
public class LeituraService {

    @Autowired
    private final LeituraRepository leituraRepository;

    public LeituraService(LeituraRepository leituraRepository) {
        this.leituraRepository = leituraRepository;
    }

    public List<Leitura> buscarTodasLeituras() {
        return leituraRepository.findAll();
    }

    public Leitura buscarLeiturasPorId(Long id) {
        Optional<Leitura> leitura = leituraRepository.findById(id);
        return leitura.orElse(null);
    }

    public Leitura salvarLeituras(Leitura atLeitura) {
        return leituraRepository.save(atLeitura);
    }

    public Leitura atualizarLeituras(Long id, Leitura atLeitura) {
        Optional<Leitura> exeLeitura = leituraRepository.findById(id);
        if (exeLeitura.isPresent()) {
            atLeitura.setId(id);
            return leituraRepository.save(atLeitura);
        } else {
            return null;
        }
    }

    public Boolean apagarLeituras(Long id) {
        Optional<Leitura> exeLeitura = leituraRepository.findById(id);
        if (exeLeitura.isPresent()) {
            leituraRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
